
function cjAjaxEngine(uri,handlerFunction,errorFunction)
{
  cjAjaxEngine(uri,handlerFunction,errorFunction,null,null);
}

function cjAjaxEngine(uri,handlerFunction,errorFunction,beforeAction,afterAction)
{
  if (handlerFunction==null)  handlerFunction = function() {};
  if (errorFunction==null)    errorFunction = function () {};

  if (beforeAction == null) beforeAction = function() {};
  if (afterAction == null) afterAction = function() {};

  var r = (window.ActiveXObject)?new ActiveXObject("Microsoft.XMLHTTP"):new XMLHttpRequest();
  if (r)
  {
    r.onreadystatechange = function()
    {     
	if (r.readyState == 4)
        {
         afterAction(); 
         if (r.status == 200)
  	 {
	   xmlDoc = r.responseXML;				
           txt = r.responseText;
           handlerFunction(txt, xmlDoc);
	 }
         else
          errorFunction();
       }
    };
    beforeAction(); 
    r.open("GET", uri);
    r.setRequestHeader("If-Modified-Since", "Sat, 1 Jan 2000 00:00:00 GMT");
    if (window.XMLHttpRequest) r.send(null);
    else                       r.send();
    return true;
  }
  else
  {
    errorFunction();
    return false;
  }
}

function cjAjaxEngineGet(uri,handlerFunction,errorFunction)
{
  return cjAjaxEngine(uri,handlerFunction,errorFunction,null,null);
}

function cjAjaxEngineGet(uri,handlerFunction,errorFunction,beforeAction,afterAction)
{
  return cjAjaxEngine(uri,handlerFunction,errorFunction,beforeAction,afterAction);
}

function cjAjaxEnginePost(uri, query, handlerFunction, errorFunction)
{
  cjAjaxEnginePost(uri, query, handlerFunction, errorFunction, null, null);
}

function cjAjaxEnginePost(uri, query, handlerFunction, errorFunction, beforeAction, afterAction)
{
    var contentType = "application/x-www-form-urlencoded; charset=UTF-8";

    if (handlerFunction==null)  handlerFunction = function() {};
    if (errorFunction==null)    errorFunction = function () {};

    if (beforeAction == null) beforeAction = function() {};
    if (afterAction == null) afterAction = function() {};
   
    if (query==null) query="";

    var r = (window.ActiveXObject)?new ActiveXObject("Microsoft.XMLHTTP"):new XMLHttpRequest();
    if (r)
    {
      r.onreadystatechange = function()
      {
	if (r.readyState == 4)
        {
         afterAction();
         if (r.status == 200)
  	 {
	   xmlDoc = r.responseXML;				
           txt = r.responseText;
           handlerFunction(txt, xmlDoc);
	 }
         else
          errorFunction();
        }
      }

     beforeAction(); 
     r.open("POST", uri, true);
     r.setRequestHeader("Content-Type", contentType);
     r.send(query);
     return true;
  }
  else
  {
    errorFunction();
    return false;
  }

}

function formParametersByName(formName)
{
  return objParameters(document.forms[formName]);
}

function formParametersById(formId)
{
  return objParameters(document.getElementById(formId));
}

function objParameters(_obj, rec)
{
      var getstr = "";

      var obj = _obj;

      if (obj.childNodes.length==1)
      {
        if (obj.childNodes[0].tagName == "FIELDSET") obj = obj.childNodes[0];
        //if (obj.childNodes[0].tagName == "TABLE") return objTable(obj.childNodes[0]);
      }


      for (var i=0; i<obj.childNodes.length; i++) {

         if (obj.childNodes[i].tagName == "INPUT") {
            if (obj.childNodes[i].type == "text" || obj.childNodes[i].type == "password" || obj.childNodes[i].type == "hidden") {
               getstr = addParameter(getstr, encodeURIComponent(obj.childNodes[i].name) + "=" + encodeURIComponent(obj.childNodes[i].value)) ;
            }
            if (obj.childNodes[i].type == "checkbox") {
               if (obj.childNodes[i].checked) {
                  getstr = addParameter(getstr,encodeURIComponent(obj.childNodes[i].name) + "=" + encodeURIComponent(obj.childNodes[i].value));
               } else {
                  getstr = addParameter(getstr,encodeURIComponent(obj.childNodes[i].name) + "=");
               }
            }
            if (obj.childNodes[i].type == "radio") {
               if (obj.childNodes[i].checked) {
                  getstr = addParameter(getstr, encodeURIComponent(obj.childNodes[i].name) + "=" + encodeURIComponent(obj.childNodes[i].value));
               }
            }
         } 
  
         if (obj.childNodes[i].tagName == "SELECT") {
            var sel = obj.childNodes[i];
            getstr = addParameter(getstr, encodeURIComponent(sel.name) + "=" + encodeURIComponent(sel.options[sel.selectedIndex].value));
         }
         
         if (obj.childNodes[i].type == "textarea") {
            getstr = addParameter(getstr, encodeURIComponent(obj.childNodes[i].name) + "=" + encodeURIComponent(obj.childNodes[i].value));
         }


         if (obj.childNodes[i].tagName=="SPAN" || obj.childNodes[i].tagName=="DIV" || obj.childNodes[i].tagName=="TABLE"
             || obj.childNodes[i].tagName=="TR" || obj.childNodes[i].tagName=="TD" || obj.childNodes[i].tagName=="TH" 
             || obj.childNodes[i].tagName=="TBODY" || obj.childNodes[i].tagName=="THEAD" || obj.childNodes[i].tagName=="TFOOT")
         {
            var s = objParameters(obj.childNodes[i]);
            getstr = addParameter(getstr,s);
          }
      }

    if (getstr.length>0)
     if (getstr.substring(getstr.length-1)=="&")
       getstr = getstr.substring(0, getstr.length-1);

    return getstr;
}

function addParameter(s, param)
{
  if (!param) return s;
  if (s!="") return s+"&"+param;
  else       return param;
}

function objTable(theTable)
{
   var getStr="";
   for( var z = 0; z < theTable.tBodies.length; z++ ) {
    for( var x = 0; x < theTable.tBodies[z].rows.length; x++ ) {
     for( var y = 0; y < theTable.tBodies[z].rows[x].cells.length; y++ ) {
         getStr+=objParameters(theTable.tBodies[z].rows[x].cells[y]);
       }
     }

   }

   return getStr;
}



function loadScript(uri)
{
  var scr = document.createElement('script'); 
  scr.setAttribute('type', 'text/javascript');
  scr.setAttribute('language','JavaScript');
  scr.setAttribute('src',uri);
  document.body.appendChild(scr); 
}

function createScript(s)
{
  var scr = document.createElement('script'); 
  scr.setAttribute('type', 'text/javascript');
  scr.setAttribute('language','JavaScript');
  scr.text=s;
  document.body.appendChild(scr); 
}

function alertHandler(txt, xmlDoc) 
{ 
  s=txt; step=1;
  while (s.length>0 && step==1)
  {
    if (s.substring(0,1)==' ') s=s.substring(1);
    else                       step=0;
  }

  if (s!='') alert(s);
} 

function emptyHandler(txt, xmlDoc) 
{ 
  
} 

function bodyHandler(txt, xmlDoc) 
{ 
  document.body.innerHTML=txt;
} 

function trimResponse(s0)
{
  if (s0==null) return s0;
  s=s0;

  while (s.length>0)
  {
    s1=s.substring(0,1);
    if (s1==' ' || s1=='\r' || s1=='\n' || s1=='\t') s=s.substring(1);
    else  return s;
  }

  return '';
}

function getPositionX(o) { var x=0; if(document.layers) x=o.pageX; else { while(eval(o)) { x+=o.offsetLeft; o=o.offsetParent; } } return x; };
function getPositionY(o) { var y=0; if(document.layers) y=o.pageY; else { while(eval(o)) { y+=o.offsetTop; o=o.offsetParent; } } return y; };

function Browser() {

  this.isIE=true;
  this.isNS=false;

  ua = navigator.userAgent;

  if (ua.indexOf("MSIE")>=0) {
    this.isIE = true;
    return;
  }

  if (ua.indexOf("Netscape")>=0)
  {
    this.isNS=true;
    this.isIE=false;
    return;
  }

  if (ua.indexOf("Mozilla")>=0) {
    this.isNS = true;
    this.isIE=false;
    return;
  }

  // Treat any other "Opera" browser as NS 6.1.
  if (ua.indexOf("Opera")>= 0) {
    this.isNS=true;
    this.isIE=false;
    return;
  }
}

var browser = new Browser();

var draggedObject = new Object();
draggedObject.zIndex = 0;

function startDrag(event, id) 
 {
  draggedObject.elem = document.getElementById(id);

  if (browser.isIE) {
    x = window.event.clientX + document.documentElement.scrollLeft
      + document.body.scrollLeft;
    y = window.event.clientY + document.documentElement.scrollTop
      + document.body.scrollTop;
  }
  else
   if (browser.isNS) {
     x = event.clientX + window.scrollX;
     y = event.clientY + window.scrollY;
  }

  draggedObject.cursorStartX = x;
  draggedObject.cursorStartY = y;
  draggedObject.elemStartLeft  = parseInt(draggedObject.elem.style.left, 10);
  draggedObject.elemStartTop   = parseInt(draggedObject.elem.style.top,  10);

  if (isNaN(draggedObject.elemStartLeft)) draggedObject.elemStartLeft = 0;
  if (isNaN(draggedObject.elemStartTop))  draggedObject.elemStartTop  = 0;

  draggedObject.elem.style.zIndex = ++draggedObject.zIndex;

  if (browser.isIE) {
    document.attachEvent("onmousemove", proceedDrag);
    document.attachEvent("onmouseup",   stopDrag);
    window.event.cancelBubble = true;
    window.event.returnValue = false;
  }
  else
   if (browser.isNS) {
     document.addEventListener("mousemove", proceedDrag,   true);
     document.addEventListener("mouseup",   stopDrag, true);
     event.preventDefault();
   }
}

function proceedDrag(event) 
 {

  if (browser.isIE) {
    x = window.event.clientX + document.documentElement.scrollLeft
      + document.body.scrollLeft;
    y = window.event.clientY + document.documentElement.scrollTop
      + document.body.scrollTop;
  }
  else
  if (browser.isNS) {
    x = event.clientX + window.scrollX;
    y = event.clientY + window.scrollY;
  }

  draggedObject.elem.style.left = (draggedObject.elemStartLeft + x - draggedObject.cursorStartX) + "px";
  draggedObject.elem.style.top  = (draggedObject.elemStartTop  + y - draggedObject.cursorStartY) + "px";

  if (browser.isIE) {
    window.event.cancelBubble = true;
    window.event.returnValue = false;
  }
  else
   if (browser.isNS)
     event.preventDefault();
}

function stopDrag(event) 
 {

  if (document.detachEvent)
   {
    document.detachEvent("onmousemove", proceedDrag);
    document.detachEvent("onmouseup",   stopDrag);
  }
  else
   if (document.removeEventListener)
   {
    document.removeEventListener("mousemove", proceedDrag,   true);
    document.removeEventListener("mouseup",   stopDrag, true);
   }
}
