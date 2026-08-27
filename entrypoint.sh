#!/bin/bash
# Start SQL Server
/opt/mssql/bin/sqlservr &
# Run initialization
/usr/src/app/init-db.sh &
# Keep the container running
wait
