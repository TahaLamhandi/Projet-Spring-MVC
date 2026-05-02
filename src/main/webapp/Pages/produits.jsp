<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>Gestion des Produits</title>
</head>
<body>
<h1>Gestion des produits | Spring MVC</h1>
recherche :
<form action="searchProduct" method="post">
    ID : <input type="text" name="idProduit" value="${idProduit}" />
    <input type="submit" value="Afficher" />
</form>
<hr />
<form action="${produitEdit != null ? 'updateProduit' : 'addProduct'}" method="post">
    <input type="hidden" name="idProduit" value="${produitEdit != null ? produitEdit.id : ''}" />
    Nom : <input type="text" name="nom" value="${produitEdit != null ? produitEdit.nom : ''}" />
    Description : <input type="text" name="description" value="${produitEdit != null ?
 produitEdit.description : ''}" />
    Prix : <input type="text" name="prix" value="${produitEdit != null ? produitEdit.prix : ''}" />
    <!-- bouton dynamique -->
    <input type="submit" value="${produitEdit != null ? 'Mettre à jour' : 'Ajouter'}"/>
</form>
<hr /> <br />
<table border="1" width="50%">
    <tr>
        <th>ID</th> <th>NOM</th> <th>DESCRIPTION</th> <th>PRIX</th> <th>Option</th>
    </tr>
    <c:forEach items="${listeProduit}" var="o">
        <tr>
            <td>${o.id}</td> <td>${o.nom}</td>
            <td>${o.description}</td> <td>${o.prix}</td>
            <td> <a href="deleteProduit?id=${o.id}"> supprimer </a> </td>
            <td> <a href="editProduit?id=${o.id}"> Modifier </a> </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>