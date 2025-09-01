package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/booklist")
public class BooklistServlet extends HttpServlet {
    private static final String query = "select ID,BOOKNAME,BOOKEDITION,BOOKPRICE from bookdata";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException cnf) {
            System.err.println("JDBC Driver not found: " + cnf.getMessage());
            cnf.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'><title>Error</title><script src='https://cdn.tailwindcss.com'></script></head><body class='flex items-center justify-center min-h-screen bg-gray-100'><div class='bg-white p-8 rounded-lg shadow-md text-center'><h1 class='text-2xl font-bold text-red-600 mb-4'>Server Error</h1><p class='text-gray-700'>Database driver not found. Please contact administrator.</p><a href='home.html' class='mt-4 inline-block bg-blue-500 hover:bg-blue-600 text-white font-semibold py-2 px-4 rounded-lg'>Go Home</a></div></body></html>");
            return; // Stop execution if driver isn't found
        }

        try {
            // 2. Establish Connection and Prepare Statement
            con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/book", "root", "Sahil@123#");
            ps = con.prepareStatement(query);

            // 3. Execute the query
            rs = ps.executeQuery();

            // Start generating HTML with modern styling and interactivity
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("    <meta charset='UTF-8'>");
            out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("    <title>Book List</title>");
            out.println("    <!-- Tailwind CSS CDN for modern styling -->");
            out.println("    <script src='https://cdn.tailwindcss.com'></script>");
            out.println("    <!-- Inter Font from Google Fonts -->");
            out.println("    <link href='https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap' rel='stylesheet'>");
            out.println("    <style>");
            out.println("        body { font-family: 'Inter', sans-serif; background-color: #f3f4f6; padding: 2rem; }");
            out.println("        table { width: 100%; border-collapse: collapse; margin-top: 1.5rem; }");
            out.println("        th, td { padding: 0.75rem; text-align: left; border-bottom: 1px solid #e5e7eb; }");
            out.println("        th { background-color: #f9fafb; cursor: pointer; user-select: none; }");
            out.println("        th:hover { background-color: #e5e7eb; }");
            out.println("        tr:hover { background-color: #f5f5f5; }");
            out.println("        .search-input { margin-bottom: 1rem; padding: 0.75rem; border: 1px solid #d1d5db; border-radius: 0.5rem; width: 100%; max-width: 24rem; }");
            out.println("    </style>");
            out.println("</head>");
            out.println("<body class='flex flex-col items-center'>");
            out.println("    <div class='w-full max-w-4xl bg-white p-8 rounded-xl shadow-lg border border-gray-200'>");
            out.println("        <h2 class='text-3xl font-bold text-center text-white bg-blue-600 py-4 rounded-t-xl -mt-8 -mx-8 mb-8 shadow-md'>Book List</h2>");

            // Search Input
            out.println("        <input type='text' id='searchInput' onkeyup='filterTable()' placeholder='Search for books...' class='search-input focus:outline-none focus:ring-2 focus:ring-blue-500'>");

            // Table structure
            out.println("        <div class='overflow-x-auto'>"); // Added for horizontal scrolling on small screens
            out.println("            <table id='bookTable' class='min-w-full divide-y divide-gray-200 rounded-lg overflow-hidden'>");
            out.println("                <thead class='bg-gray-50'>");
            out.println("                    <tr>");
            out.println("                        <th class='px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider rounded-tl-lg' onclick='sortTable(0)'>Book ID</th>");
            out.println("                        <th class='px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider' onclick='sortTable(1)'>Book Name</th>");
            out.println("                        <th class='px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider' onclick='sortTable(2)'>Book Edition</th>");
            out.println("                        <th class='px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider rounded-tr-lg' onclick='sortTable(3)'>Book Price</th>");
            out.println("                    </tr>");
            out.println("                </thead>");
            out.println("                <tbody class='bg-white divide-y divide-gray-200'>");

            // Populate table rows with data from ResultSet
            while (rs.next()) {
                out.println("                    <tr>");
                out.println("                        <td class='px-6 py-4 whitespace-nowrap'>" + rs.getInt(1) + "</td>");
                out.println("                        <td class='px-6 py-4 whitespace-nowrap'>" + rs.getString(2) + "</td>");
                out.println("                        <td class='px-6 py-4 whitespace-nowrap'>" + rs.getString(3) + "</td>");
                out.println("                        <td class='px-6 py-4 whitespace-nowrap'>" + rs.getFloat(4) + "</td>");
                out.println("                    </tr>");
            }

            out.println("                </tbody>");
            out.println("            </table>");
            out.println("        </div>"); // End of overflow-x-auto

            // Navigation link
            out.println("        <div class='mt-8 text-center'>");
            out.println("            <a href='home.html' class='inline-block bg-blue-600 hover:bg-blue-700 text-white font-semibold py-3 px-6 rounded-lg shadow-md transition duration-300 ease-in-out transform hover:scale-105'>HOME</a>");
            out.println("        </div>");

            out.println("    </div>"); // End of main content div

            // JavaScript for interactivity
            out.println("    <script>");
            out.println("        let sortDirections = {}; // To keep track of sort direction for each column");

            out.println("        function filterTable() {");
            out.println("            const input = document.getElementById('searchInput');");
            out.println("            const filter = input.value.toLowerCase();");
            out.println("            const table = document.getElementById('bookTable');");
            out.println("            const tr = table.getElementsByTagName('tr');");

            out.println("            // Loop through all table rows, and hide those who don't match the search query");
            out.println("            for (let i = 1; i < tr.length; i++) { // Start from 1 to skip header row");
            out.println("                let rowVisible = false;");
            out.println("                const td = tr[i].getElementsByTagName('td');");
            out.println("                for (let j = 0; j < td.length; j++) {");
            out.println("                    const cell = td[j];");
            out.println("                    if (cell) {");
            out.println("                        if (cell.textContent.toLowerCase().indexOf(filter) > -1) {");
            out.println("                            rowVisible = true;");
            out.println("                            break;");
            out.println("                        }");
            out.println("                    }");
            out.println("                }");
            out.println("                tr[i].style.display = rowVisible ? '' : 'none';");
            out.println("            }");
            out.println("        }");

            out.println("        function sortTable(n) {");
            out.println("            const table = document.getElementById('bookTable');");
            out.println("            let rows = Array.from(table.rows).slice(1); // Get all rows except the header");
            out.println("            let switching = true;");
            out.println("            let i, x, y, shouldSwitch;");
            out.println("            let dir = sortDirections[n] || 'asc'; // Get current direction or default to 'asc'");
            out.println("            let switchcount = 0;");

            out.println("            while (switching) {");
            out.println("                switching = false;");
            out.println("                for (i = 0; i < (rows.length - 1); i++) {");
            out.println("                    shouldSwitch = false;");
            out.println("                    x = rows[i].getElementsByTagName('td')[n];");
            out.println("                    y = rows[i + 1].getElementsByTagName('td')[n];");

            out.println("                    let xContent = x.textContent || x.innerText;");
            out.println("                    let yContent = y.textContent || y.innerText;");

            out.println("                    // Handle numeric sorting for Book ID and Book Price");
            out.println("                    if (n === 0 || n === 3) { // Book ID or Book Price column");
            out.println("                        xContent = parseFloat(xContent);");
            out.println("                        yContent = parseFloat(yContent);");
            out.println("                    }");

            out.println("                    if (dir === 'asc') {");
            out.println("                        if (xContent > yContent) {");
            out.println("                            shouldSwitch = true;");
            out.println("                            break;");
            out.println("                        }");
            out.println("                    } else if (dir === 'desc') {");
            out.println("                        if (xContent < yContent) {");
            out.println("                            shouldSwitch = true;");
            out.println("                            break;");
            out.println("                        }");
            out.println("                    }");
            out.println("                }");
            out.println("                if (shouldSwitch) {");
            out.println("                    rows[i].parentNode.insertBefore(rows[i + 1], rows[i]);");
            out.println("                    switching = true;");
            out.println("                    switchcount++;");
            out.println("                } else {");
            out.println("                    // If no switches, and it's the first pass, change direction");
            out.println("                    if (switchcount === 0 && dir === 'asc') {");
            out.println("                        dir = 'desc';");
            out.println("                        switching = true;");
            out.println("                    }");
            out.println("                }");
            out.println("            }");
            out.println("            sortDirections[n] = dir; // Save the new direction");
            out.println("        }");
            out.println("    </script>");
            out.println("</body>");
            out.println("</html>");

        } catch (SQLException se) {
            // Handle SQL-related errors
            System.err.println("SQLException in BooklistServlet: " + se.getMessage());
            se.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'><title>Error</title><script src='https://cdn.tailwindcss.com'></script></head><body class='flex items-center justify-center min-h-screen bg-gray-100'><div class='bg-white p-8 rounded-lg shadow-md text-center'><h1 class='text-2xl font-bold text-red-600 mb-4'>Database Error</h1><p class='text-gray-700'>" + se.getMessage() + "</p><a href='home.html' class='mt-4 inline-block bg-blue-500 hover:bg-blue-600 text-white font-semibold py-2 px-4 rounded-lg'>Go Home</a></div></body></html>");
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            System.err.println("An unexpected error occurred in BooklistServlet: " + e.getMessage());
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'><title>Error</title><script src='https://cdn.tailwindcss.com'></script></head><body class='flex items-center justify-center min-h-screen bg-gray-100'><div class='bg-white p-8 rounded-lg shadow-md text-center'><h1 class='text-2xl font-bold text-red-600 mb-4'>Server Error</h1><p class='text-gray-700'>An unexpected server error occurred. Please try again later.</p><a href='home.html' class='mt-4 inline-block bg-blue-500 hover:bg-blue-600 text-white font-semibold py-2 px-4 rounded-lg'>Go Home</a></div></body></html>");
        } finally {
            // 5. Close JDBC resources
            try {
                if (rs != null) rs.close();
            } catch (SQLException e) {
                System.err.println("Error closing ResultSet: " + e.getMessage());
                e.printStackTrace();
            }
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.err.println("Error closing PreparedStatement: " + e.getMessage());
                e.printStackTrace();
            }
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                System.err.println("Error closing Connection: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp); // BooklistServlet primarily handles GET requests
    }
}
