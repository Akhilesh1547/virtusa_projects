
-- this is the edge case if any table exixts
DROP TABLE IF EXISTS SalesTransactions;
DROP TABLE IF EXISTS Products;
DROP TABLE IF EXISTS Categories;

-- now time for creating the tables

CREATE TABLE Categories (
    CategoryID INT PRIMARY KEY,
    CategoryName VARCHAR(50)
);

CREATE TABLE Products (
    ProductID INT PRIMARY KEY,
    ProductName VARCHAR(100),
    CategoryID INT,
    Price DECIMAL(10,2),
    StockCount INT,
    ExpiryDate DATE,
    FOREIGN KEY (CategoryID) REFERENCES Categories(CategoryID)
);

CREATE TABLE SalesTransactions (
    TransactionID INT PRIMARY KEY,
    ProductID INT,
    Quantity INT,
    TotalAmount DECIMAL(10,2),
    TransactionDate DATE,
    FOREIGN KEY (ProductID) REFERENCES Products(ProductID)
);

-- now lets insert dummy data into the tables

INSERT INTO Categories VALUES
(1, 'Dairy'),
(2, 'Snacks'),
(3, 'Beverages'),
(4, 'Produce');
-- SELECT * FROM categories;

INSERT INTO Products VALUES
(101, 'Milk', 1, 50, 120, CURDATE() + INTERVAL 5 DAY),
(102, 'Cheese', 1, 200, 30, CURDATE() + INTERVAL 20 DAY),
(103, 'Chips', 2, 30, 200, CURDATE() + INTERVAL 90 DAY),
(104, 'Juice', 3, 80, 60, CURDATE() + INTERVAL 6 DAY),
(105, 'Apple', 4, 10, 300, CURDATE() + INTERVAL 3 DAY),
(106, 'Bread', 1, 40, 20, CURDATE() + INTERVAL 2 DAY),
(107, 'Soda', 3, 60, 150, CURDATE() + INTERVAL 180 DAY),
(108, 'Biscuits', 2, 25, 80, CURDATE() + INTERVAL 120 DAY);
-- SELECT * FROM products;

INSERT INTO SalesTransactions VALUES
(1, 101, 10, 500, CURDATE() - INTERVAL 10 DAY),
(2, 103, 20, 600, CURDATE() - INTERVAL 5 DAY),
(3, 104, 5, 400, CURDATE() - INTERVAL 3 DAY),
(4, 105, 50, 500, CURDATE() - INTERVAL 15 DAY),
(5, 107, 15, 900, CURDATE() - INTERVAL 20 DAY),
(6, 101, 5, 250, CURDATE() - INTERVAL 40 DAY);
-- SELECT * FROM salestransactions

-- Now the queries to excute

-- 1. Products expiring in next 7 days with stock > 50
SELECT 
    ProductID,
    ProductName,
    StockCount,
    ExpiryDate
FROM Products
WHERE ExpiryDate BETWEEN CURDATE() AND CURDATE() + INTERVAL 7 DAY
AND StockCount > 50;

-- 2. Products not sold in last 60 days
SELECT 
    P.ProductID,
    P.ProductName
FROM Products P
LEFT JOIN SalesTransactions S
ON P.ProductID = S.ProductID 
AND S.TransactionDate >= CURDATE() - INTERVAL 60 DAY
WHERE S.ProductID IS NULL;

-- 3. Revenue Contribution
SELECT 
    C.CategoryName,
    SUM(S.TotalAmount) AS TotalRevenue
FROM SalesTransactions S
JOIN Products P ON S.ProductID = P.ProductID
JOIN Categories C ON P.CategoryID = C.CategoryID
WHERE MONTH(S.TransactionDate) = MONTH(CURDATE() - INTERVAL 1 MONTH)
AND YEAR(S.TransactionDate) = YEAR(CURDATE() - INTERVAL 1 MONTH)
GROUP BY C.CategoryName
ORDER BY TotalRevenue DESC;