# Use an official Ubuntu base image
FROM ubuntu:latest

# Update package lists and install a simple package (e.g., curl)
RUN apt-get update && \
    apt-get install -y curl && \
    rm -rf /var/lib/apt/lists/*

# Set the working directory inside the container
WORKDIR /app

