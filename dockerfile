# Use a lightweight Node image
FROM node:20-alpine

# Set working directory
WORKDIR /app

# Copy package files and install dependencies
COPY package*.json ./
RUN npm install

# Copy the rest of the project
COPY . .

# Build the Vite app
RUN npm run build

# Install a lightweight static server
RUN npm install -g serve

# Expose port
EXPOSE 5111

# Serve the build folder
CMD ["serve", "-s", "dist", "-l", "5111"]
