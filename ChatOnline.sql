CREATE DATABASE ChatOnline;
GO

USE ChatOnline;
GO

-- Users
CREATE TABLE Users (
    UserID VARCHAR(20) PRIMARY KEY,
    Username VARCHAR(50) NOT NULL UNIQUE,
    Fullname NVARCHAR(100),
    PasswordHash VARCHAR(255) NOT NULL,
    Email VARCHAR(100) UNIQUE NOT NULL,
    Phone VARCHAR(15),
    Status VARCHAR(10) CHECK (Status IN ('Online','Offline')) DEFAULT 'Offline',
    UserRole VARCHAR(10) CHECK (UserRole IN ('User','Admin')) DEFAULT 'User',
    CreatedAt DATETIME DEFAULT GETDATE(),
    LastLogin DATETIME
);
GO

-- Friend Requests
CREATE TABLE FriendRequests (
    RequestID VARCHAR(50) PRIMARY KEY,
    FromUserID VARCHAR(20) NOT NULL,
    ToUserID VARCHAR(20) NOT NULL,
    Status VARCHAR(20) CHECK (Status IN ('pending','accepted','rejected')) DEFAULT 'pending',
    SentAt DATETIME DEFAULT GETDATE(),

    FOREIGN KEY (FromUserID) REFERENCES Users(UserID),
    FOREIGN KEY (ToUserID) REFERENCES Users(UserID)
);
GO

-- Groups
CREATE TABLE Groups (
    GroupID VARCHAR(20) PRIMARY KEY,
    GroupName NVARCHAR(100) NOT NULL,
    CreatedBy VARCHAR(20),
    CreatedAt DATETIME DEFAULT GETDATE(),

    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID)
);
GO

-- Messages
CREATE TABLE Messages (
    MessageID VARCHAR(50) PRIMARY KEY,
    SenderID VARCHAR(20) NOT NULL,
    ReceiverID VARCHAR(20),
    GroupID VARCHAR(20),
    Content NVARCHAR(MAX),
    MessageType VARCHAR(10) CHECK (MessageType IN ('Text','Image','File')) DEFAULT 'Text',
    SentAt DATETIME DEFAULT GETDATE(),
    Status VARCHAR(10) CHECK (Status IN ('Sent','Seen')) DEFAULT 'Sent',

    FOREIGN KEY (SenderID) REFERENCES Users(UserID),
    FOREIGN KEY (ReceiverID) REFERENCES Users(UserID),
    FOREIGN KEY (GroupID) REFERENCES Groups(GroupID)
);
GO

-- Group Members
CREATE TABLE GroupMembers (
    GroupID VARCHAR(20),
    UserID VARCHAR(20),
    JoinedAt DATETIME DEFAULT GETDATE(),

    PRIMARY KEY (GroupID, UserID),

    FOREIGN KEY (GroupID) REFERENCES Groups(GroupID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
);
GO

-- Index
CREATE INDEX IX_Messages_SenderReceiver
ON Messages(SenderID, ReceiverID);

CREATE INDEX IX_Messages_SentAt
ON Messages(SentAt);

CREATE INDEX IX_FriendRequests_ToUser
ON FriendRequests(ToUserID, Status);

CREATE INDEX IX_FriendRequests_FromUser
ON FriendRequests(FromUserID, Status);
GO

-- Dữ liệu mẫu
INSERT INTO Users
(UserID, Username, Fullname, PasswordHash, Email, Status, UserRole)
VALUES
('user_admin',
 'admin',
 N'Administrator',
 '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918',
 'admin@chatapp.com',
 'Online',
 'Admin');
GO

-- Xóa procedure nếu đã tồn tại
IF OBJECT_ID('GetMessagesBetweenUsers', 'P') IS NOT NULL
    DROP PROCEDURE GetMessagesBetweenUsers;
GO

CREATE PROCEDURE GetMessagesBetweenUsers
    @UserID1 VARCHAR(20),
    @UserID2 VARCHAR(20),
    @Limit INT = 50,
    @Offset INT = 0
AS
BEGIN
    SELECT
        m.*,
        u.Username AS SenderName,
        u.Fullname AS SenderFullname
    FROM Messages m
    INNER JOIN Users u
        ON m.SenderID = u.UserID
    WHERE
        (m.SenderID = @UserID1 AND m.ReceiverID = @UserID2)
        OR
        (m.SenderID = @UserID2 AND m.ReceiverID = @UserID1)
    ORDER BY m.SentAt DESC
    OFFSET @Offset ROWS
    FETCH NEXT @Limit ROWS ONLY;
END;
GO

-- Xóa procedure nếu đã tồn tại
IF OBJECT_ID('GetFriendsList', 'P') IS NOT NULL
    DROP PROCEDURE GetFriendsList;
GO

CREATE PROCEDURE GetFriendsList
    @UserID VARCHAR(20)
AS
BEGIN
    SELECT DISTINCT u.*
    FROM Users u
    WHERE u.UserID IN
    (
        SELECT FromUserID
        FROM FriendRequests
        WHERE ToUserID = @UserID
          AND Status = 'accepted'

        UNION

        SELECT ToUserID
        FROM FriendRequests
        WHERE FromUserID = @UserID
          AND Status = 'accepted'
    );
END;
GO