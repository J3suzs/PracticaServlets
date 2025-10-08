package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "miServlet2", urlPatterns= "/pag2")
public class MiServlet2 extends HttpServlet {
    public MiServlet2() {
        
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        String nombre = (String) req.getAttribute("nombre");
        String apellido = (String) req.getAttribute("apellido");
        String fechaNacimiento = (String) req.getAttribute("fechaNacimiento");
        String clave = generarClave(nombre, apellido, fechaNacimiento);     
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
                + "}\r\n"
                + "\r\n"
                + ".info-text {\r\n"
                + "  color: #fff;\r\n"
                + "  font-size: 16px;\r\n"
                + "  margin: 15px 0;\r\n"
                + "  text-align: center;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".clave-box {\r\n"
                + "  background: rgba(255,255,255,.1);\r\n"
                + "  padding: 20px;\r\n"
                + "  margin: 30px 0;\r\n"
                + "  border-radius: 5px;\r\n"
                + "  text-align: center;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".clave-label {\r\n"
                + "  color: #aaa;\r\n"
                + "  font-size: 14px;\r\n"
                + "  margin-bottom: 10px;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".clave-value {\r\n"
                + "  color: #fff;\r\n"
                + "  font-size: 32px;\r\n"
                + "  font-weight: bold;\r\n"
                + "  letter-spacing: 4px;\r\n"
                + "}</style>");
        
        out.println("<div class=\"login-box\">");
        out.println("  <p>Datos Registrados</p>");
        out.println("  <div class=\"info-text\"><strong>Nombre:</strong> " + nombre + "</div>");
        out.println("  <div class=\"info-text\"><strong>Apellido:</strong> " + apellido + "</div>");
        out.println("  <div class=\"info-text\"><strong>Fecha:</strong> " + fechaNacimiento + "</div>");
        out.println("  <div class=\"clave-box\">");
        out.println("    <div class=\"clave-label\">Tu clave generada:</div>");
        out.println("    <div class=\"clave-value\">" + clave + "</div>");
        out.println("  </div>");
        out.println("  <form action=\"/pag\" method=\"GET\">");
        out.println("    <button type=\"submit\">");
        out.println("      <span></span><span></span><span></span><span></span>");
        out.println("      Volver");
        out.println("    </button>");
        out.println("  </form>");
        out.println("</div>");
        out.println("</body></html>");
    }
    
    private String generarClave(String nombre, String apellido, String fechaNacimiento) {
        String parteNombre = nombre.substring(0, 2).toUpperCase();
        String parteApellido = apellido.substring(0, 1).toUpperCase();
        String[] fecha = fechaNacimiento.split("-");
        String anio = fecha[0].substring(2);
        String mes = fecha[1];  
        String dia = fecha[2]; 
        return parteNombre + parteApellido + anio + mes + dia;
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        
        out.println("<html><body><h1>42</h1></body></html>");
    }
}