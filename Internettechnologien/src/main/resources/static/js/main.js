$( document ).ready(function() {
	$.getJSON("http://fhnw.i.schaaf.es:40080/api/customers").done(handleCustomerlistReply);
	
	$("#filterButton").click(function() {
        applyFilter();
    });
    
    $("#filterButton").click(function() {
        removeEventListener();
    });
    
});

function handleCustomerlistReply(kunden) {
	$("#tblKundenliste tbody").empty();
	
	for (let kunde of kunden) {
		addCustomerToList(kunde);
	}
}

/*function addCustomerToList(kunde) {
	$("#tblKundenliste tbody").append("<tr><td>" + kunde['firstname'] + " " + kunde['lastname'] + "</td>"
	+ "<td>" + kunde['email'] + "</td></tr>" + "<br>");
}*/

function addCustomerToList(customer) {
	var link = "javascript:showCustomerDetails("+customer["id"]+")";
	
	$("#tblKundenliste tbody").append("<tr><td><a href='" + link + "'>" + customer['firstname'] + " " + customer['lastname'] + "</a></td>"
	 +"<td>" + customer['email'] + "<td>" + customer['studiengang'] + "</td>" + "</td></tr>" + "<br>");
}

function handleCustomerDetailReply(customer) {
	$("#lblKndDetailVorname").text(customer['firstname']);
	$("#lblKndDetailNachname").text(customer['lastname']);
	$("#lblKndDetailStudiengang").text(customer['studiengang']);
	$("#lblKndDetailEmail").text(customer['email']);
	$("#lblKndDetailId").text(customer['id']);
}

function showCustomerDetails(id) {
	$.getJSON("http://fhnw.i.schaaf.es:40080/api/customer/"+id).done(handleCustomerDetailReply);
}

$("#refreshButton").click(function() { 
	$.getJSON("http://fhnw.i.schaaf.es:40080/api/customers").done(handleCustomerlistReply);
})

function applyFilter() {
    let filter = $('#KundenSuche').val();
    $.getJSON("http://fhnw.i.schaaf.es:40080/api/customers", {"filter": filter}).done(handleCustomerlistReply);
}