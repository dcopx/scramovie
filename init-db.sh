#!/bin/bash
# Wait for SQL Server to start
sleep 20
# Run the SQL command to create the database, adding -C to trust the certificate
/opt/mssql-tools18/bin/sqlcmd -S localhost -U sa -P YourStrongPassword123 -C -Q 'IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = '\''scramovie'\'') CREATE DATABASE scramovie'
