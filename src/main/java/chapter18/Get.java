package chapter18;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;

@WebServlet(urlPatterns={"/chapter18/get"})
public class Get extends HttpServlet {
    public void doGet (
        HttpServletRequest request, HttpServletResponse response
    ) throws ServletException, IOException {
        PrintWriter out=response.getWriter();
        Page.header(out);

        Cookie[] cookies=request.getCookies(); // 1
        if (cookies!=null) { // 2
            for (Cookie cookie : cookies) { // 3
                String name=cookie.getName();
                String value=cookie.getValue(); // 4
                out.println("<p>"+name+" : "+value+"</p>");
            }
        } else {
            out.println("クッキーは存在しません");
        }

        Page.footer(out);
    }
}