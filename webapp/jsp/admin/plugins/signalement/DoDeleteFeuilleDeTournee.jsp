<%@page import="fr.paris.lutece.plugins.dansmarue.business.entities.FeuilleDeTournee"%>
<%@ page errorPage="../../ErrorPage.jsp"%>
<jsp:useBean id="deleteFeuilleDeTournee" scope="session"
	class="fr.paris.lutece.plugins.dansmarue.web.ManageFeuilleDeTourneeJspBean" />
<%
    deleteFeuilleDeTournee.init( request,  "FEUILLE_DE_TOURNEE", FeuilleDeTournee.RESOURCE_TYPE, FeuilleDeTournee.PERMISSION_DELETE );
    response.sendRedirect( deleteFeuilleDeTournee.doDeleteFeuilleDeTournee( request ) );
%>
