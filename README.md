# ShrinkWatch - Product Shrinkflation Tracker

A comprehensive tool designed to track and monitor product shrinkflation - the practice of reducing product sizes while maintaining or increasing prices.

## Project Structure

```
ShrinkWatch/
├── frontend/           # Frontend application (HTML/CSS/JS)
│   ├── index.html     # Main application interface
│   └── package.json   # Frontend dependencies
├── backend/           # Spring Boot backend API
│   ├── src/main/java/com/shrinkwatch/
│   │   ├── controllers/    # REST API controllers
│   │   ├── models/         # Data models
│   │   ├── repositories/   # Data access layer
│   │   ├── config/         # Configuration classes
│   │   └── ShrinkWatchBackendApplication.java
│   ├── pom.xml        # Maven dependencies
│   └── src/main/resources/application.properties
├── API_DOCUMENTATION.md
├── SETUP.md
└── README.md
```

## Features

- **Product Search**: Search products by name or barcode
- **Version Tracking**: View complete product history and versions (Version 1, 2, 3)
- **Shrinkflation Detection**: Track price and size changes over time
- **Comparison Tools**: Compare different product versions
- **Autocomplete**: Smart suggestions for product names and barcodes
- **Persistent Data**: PostgreSQL database for data persistence

## Quick Start

### Prerequisites

- **Java 17+** - Download from [Adoptium](https://adoptium.net/)
- **Maven 3.6+** - Download from [Apache Maven](https://maven.apache.org/download.cgi)
- **PostgreSQL 14+** - Download from [PostgreSQL](https://www.postgresql.org/download/)
- **Python 3.6+** - For frontend server (optional)

### Database Setup

1. **Install PostgreSQL** (if not already installed):
   ```bash
   # macOS with Homebrew
   brew install postgresql@15
   brew services start postgresql@15
   ```

2. **Create Database**:
   ```bash
   createdb shrinkwatch
   ```

### Backend (Spring Boot)

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Build and run the application:
   ```bash
   mvn spring-boot:run
   ```

   The backend will start on `http://localhost:8081`

### Frontend (Static HTML)

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```

2. Start the development server:
   ```bash
   # Option 1: Using Python (recommended)
   python3 -m http.server 3000
   
   # Option 2: Using Node.js (if available)
   npx live-server --port=3000 --open=/index.html
   ```

   The frontend will be available at `http://localhost:3000`

## API Endpoints

- `GET /api/about` - Get application information
- `GET /api/search` - Get all products
- `GET /api/search/search?query={term}` - Search products
- `GET /api/search/suggestions/names` - Get product name suggestions
- `GET /api/search/suggestions/barcodes` - Get barcode suggestions
- `GET /api/search/product/{name}` - Get product details by name
- `GET /api/search/barcode/{barcode}` - Get product by barcode

## Database

The application uses **PostgreSQL** for persistent data storage with sample data that includes:

**8 Products × 3 Versions Each = 24 Total Products**

- **Coca-Cola Classic**: Version 1 (330ml) to Version 2 (300ml) to Version 3 (300ml, price increase)
- **Doritos Nacho Cheese**: Version 1 (275g) to Version 2 (240g) to Version 3 (240g, price increase)
- **Oreo Original**: Version 1 (405g) to Version 2 (354g) to Version 3 (354g, price increase)
- **Pringles Original**: Version 1 (147g) to Version 2 (136g) to Version 3 (136g, price increase)
- **Snickers Bar**: Version 1 (53g) to Version 2 (45g) to Version 3 (45g, price increase)
- **Gatorade Orange**: Version 1 (946ml) to Version 2 (828ml) to Version 3 (828ml, price increase)
- **Cheerios Original**: Version 1 (510g) to Version 2 (453g) to Version 3 (453g, price increase)
- **Ben & Jerry's Vanilla**: Version 1 (454g) to Version 2 (397g) to Version 3 (397g, price increase)

## License

MIT License 
