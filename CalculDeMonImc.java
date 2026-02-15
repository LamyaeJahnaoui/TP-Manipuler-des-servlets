package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class CalculDeMonImc
 */
@WebServlet("/CalculDeMonImc")
public class CalculDeMonImc extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CalculDeMonImc() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	 response.getWriter().println("Veuillez utiliser le formulaire.");
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	/*
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    // TODO Auto-generated method stub
    // doGet(request, response);
    
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    String poidsParam = request.getParameter("poids");
    String tailleParam = request.getParameter("taille");

    out.println("<!DOCTYPE html>");
    out.println("<html>");
    out.println("<head><meta charset='UTF-8'><title>IMC</title></head>");
    out.println("<body>");

    try {
        double poids = Double.parseDouble(poidsParam);
        double taille = Double.parseDouble(tailleParam);

        double imc = poids / (taille * taille);

        out.println("<h1>Calcul de votre IMC</h1>");
        out.println("<p>Poids : " + poids + " kg</p>");
        out.println("<p>Taille : " + taille + " m</p>");
        out.println("<h2>Votre IMC est : " + String.format(\"%.2f\", imc) + "</h2>");

    } catch (Exception e) {
        out.println("<h2>Erreur : paramètres invalides.</h2>");
        out.println("<p>Exemple d'URL :</p>");
        out.println("<p>?poids=94&taille=1.86</p>");
    }

    out.println("</body>");
    out.println("</html>");
}
*/




protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    String poidsParam = request.getParameter("poids");
    String tailleParam = request.getParameter("taille");

    out.println("<!DOCTYPE html>");
    out.println("<html><head><meta charset='UTF-8'><title>IMC</title></head><body>");

    try {
        double poids = Double.parseDouble(poidsParam);
        double taille = Double.parseDouble(tailleParam);

        // Création de l'objet Imc
        Imc monImc = new Imc(taille, poids);

        // Calcul via l'objet
        double resultat = monImc.calcul();

        out.println("<h1>Calcul de votre IMC</h1>");
        out.println("<p>Poids : " + poids + " kg</p>");
        out.println("<p>Taille : " + taille + " m</p>");
        out.println("<h2>Votre IMC est : " + String.format("%.2f", resultat) + "</h2>");

    } catch (Exception e) {
        out.println("<h2>Erreur : paramètres invalides.</h2>");
    }

    out.println("</body></html>");
}

}


