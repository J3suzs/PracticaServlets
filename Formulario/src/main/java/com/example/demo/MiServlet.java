package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "miServlet", urlPatterns= "/pag")
public class MiServlet extends HttpServlet {
    public MiServlet() {
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<style>/* From Uiverse.io by glisovic01 */ \r\n"
                + ".login-box {\r\n"
                + "  position: absolute;\r\n"
                + "  top: 50%;\r\n"
                + "  left: 50%;\r\n"
                + "  width: 400px;\r\n"
                + "  padding: 40px;\r\n"
                + "  margin: 20px auto;\r\n"
                + "  transform: translate(-50%, -55%);\r\n"
                + "  background: rgba(0,0,0,.9);\r\n"
                + "  box-sizing: border-box;\r\n"
                + "  box-shadow: 0 15px 25px rgba(0,0,0,.6);\r\n"
                + "  border-radius: 10px;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box p:first-child {\r\n"
                + "  margin: 0 0 30px;\r\n"
                + "  padding: 0;\r\n"
                + "  color: #fff;\r\n"
                + "  text-align: center;\r\n"
                + "  font-size: 1.5rem;\r\n"
                + "  font-weight: bold;\r\n"
                + "  letter-spacing: 1px;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box .user-box {\r\n"
                + "  position: relative;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box .user-box input {\r\n"
                + "  width: 100%;\r\n"
                + "  padding: 10px 0;\r\n"
                + "  font-size: 16px;\r\n"
                + "  color: #fff;\r\n"
                + "  margin-bottom: 30px;\r\n"
                + "  border: none;\r\n"
                + "  border-bottom: 1px solid #fff;\r\n"
                + "  outline: none;\r\n"
                + "  background: transparent;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box .user-box label {\r\n"
                + "  position: absolute;\r\n"
                + "  top: 0;\r\n"
                + "  left: 0;\r\n"
                + "  padding: 10px 0;\r\n"
                + "  font-size: 16px;\r\n"
                + "  color: #fff;\r\n"
                + "  pointer-events: none;\r\n"
                + "  transition: .5s;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box .user-box input:focus ~ label,\r\n"
                + ".login-box .user-box input:valid ~ label {\r\n"
                + "  top: -20px;\r\n"
                + "  left: 0;\r\n"
                + "  color: #fff;\r\n"
                + "  font-size: 12px;\r\n"
                + "}\r\n"
                + "\r\n"
                + "/* Estilo para el botón animado */\r\n"
                + ".login-box button {\r\n"
                + "  position: relative;\r\n"
                + "  display: inline-block;\r\n"
                + "  padding: 10px 20px;\r\n"
                + "  font-weight: bold;\r\n"
                + "  color: #fff;\r\n"
                + "  font-size: 16px;\r\n"
                + "  text-transform: uppercase;\r\n"
                + "  overflow: hidden;\r\n"
                + "  transition: .5s;\r\n"
                + "  letter-spacing: 3px;\r\n"
                + "  background: transparent;\r\n"
                + "  border: none;\r\n"
                + "  cursor: pointer;\r\n"
                + "  margin-top: 40px;\r\n"
                + "  border-radius: 5px;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box button:hover {\r\n"
                + "  background: #fff;\r\n"
                + "  color: #272727;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box button span {\r\n"
                + "  position: absolute;\r\n"
                + "  display: block;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box button span:nth-child(1) {\r\n"
                + "  top: 0;\r\n"
                + "  left: -100%;\r\n"
                + "  width: 100%;\r\n"
                + "  height: 2px;\r\n"
                + "  background: linear-gradient(90deg, transparent, #fff);\r\n"
                + "  animation: btn-anim1 1.5s linear infinite;\r\n"
                + "}\r\n"
                + "\r\n"
                + "@keyframes btn-anim1 {\r\n"
                + "  0% { left: -100%; }\r\n"
                + "  50%, 100% { left: 100%; }\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box button span:nth-child(2) {\r\n"
                + "  top: -100%;\r\n"
                + "  right: 0;\r\n"
                + "  width: 2px;\r\n"
                + "  height: 100%;\r\n"
                + "  background: linear-gradient(180deg, transparent, #fff);\r\n"
                + "  animation: btn-anim2 1.5s linear infinite;\r\n"
                + "  animation-delay: .375s;\r\n"
                + "}\r\n"
                + "\r\n"
                + "@keyframes btn-anim2 {\r\n"
                + "  0% { top: -100%; }\r\n"
                + "  50%, 100% { top: 100%; }\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box button span:nth-child(3) {\r\n"
                + "  bottom: 0;\r\n"
                + "  right: -100%;\r\n"
                + "  width: 100%;\r\n"
                + "  height: 2px;\r\n"
                + "  background: linear-gradient(270deg, transparent, #fff);\r\n"
                + "  animation: btn-anim3 1.5s linear infinite;\r\n"
                + "  animation-delay: .75s;\r\n"
                + "}\r\n"
                + "\r\n"
                + "@keyframes btn-anim3 {\r\n"
                + "  0% { right: -100%; }\r\n"
                + "  50%, 100% { right: 100%; }\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box button span:nth-child(4) {\r\n"
                + "  bottom: -100%;\r\n"
                + "  left: 0;\r\n"
                + "  width: 2px;\r\n"
                + "  height: 100%;\r\n"
                + "  background: linear-gradient(360deg, transparent, #fff);\r\n"
                + "  animation: btn-anim4 1.5s linear infinite;\r\n"
                + "  animation-delay: 1.125s;\r\n"
                + "}\r\n"
                + "\r\n"
                + "@keyframes btn-anim4 {\r\n"
                + "  0% { bottom: -100%; }\r\n"
                + "  50%, 100% { bottom: 100%; }\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box p:last-child {\r\n"
                + "  color: #aaa;\r\n"
                + "  font-size: 14px;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box a.a2 {\r\n"
                + "  color: #fff;\r\n"
                + "  text-decoration: none;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".login-box a.a2:hover {\r\n"
                + "  background: transparent;\r\n"
                + "  color: #aaa;\r\n"
                + "  border-radius: 5px;\r\n"
                + "}</style>");
        
        out.println("<div class=\"login-box\">");
        out.println("  <p>Registro</p>");
        out.println("  <form action=\"/pag\" method=\"POST\">");
        out.println("    <div class=\"user-box\">");
        out.println("      <input required name=\"nombre\" type=\"text\">");
        out.println("      <label>Nombre</label>");
        out.println("    </div>");
        out.println("    <div class=\"user-box\">");
        out.println("      <input required name=\"apellido\" type=\"text\">");
        out.println("      <label>Apellido</label>");
        out.println("    </div>");
        out.println("    <div class=\"user-box\">");
        out.println("      <input required name=\"fechaNacimiento\" type=\"date\" style=\"color: #fff;\">");
        out.println("      <label style=\"top: -20px; font-size: 12px; color: #fff;\">Fecha de nacimiento</label>");
        out.println("    </div>");
        out.println("    <button type=\"submit\">");
        out.println("      <span></span><span></span><span></span><span></span>");
        out.println("      Enviar");
        out.println("    </button>");
        out.println("  </form>");
        out.println("</div>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String fechaNacimiento = req.getParameter("fechaNacimiento");
        req.setAttribute("nombre", nombre);
        req.setAttribute("apellido", apellido);
        req.setAttribute("fechaNacimiento", fechaNacimiento);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/pag2");
        dispatcher.forward(req, resp);
    }
}
