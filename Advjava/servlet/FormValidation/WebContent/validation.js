function validate(frm)
{
	//set vflag to "yes" indicating client side form validations are done
	frm.vflag.value="yes";
	//set styles to error messages
	document.getElementById("nameErr").inner.HTML="";
	document.getElementById("ageErr").inner.HTML="";
	document.getElementById("nameErr").style="color:red";
	document.getElementById("nameErr").style="color:red";
	
	//read form data
	var name=frm.pname.value;
	var age=frm.page.value;
	//perform client side validations
	if(name=="")
		{
		document.getElementById("nameErr").innerHtml="Person name is mandatory";
		frm.pname.focus();
		return false;
		}
	if(age=="")
	    {
		document.getElementById("nameErr").innerHtml="Person age is mandatory";
		frm.pname.focus();
		return false;
	    }
	else{
		if(isNaN(age)){ //checks whether age is numeric value or not
			document.getElementById("nameErr").innerHtml="Person age must be numeric value";
			frm.page.focus();
			frm.page.value="";
			return false;
		} 
			
	}//else
	return true;
}//function