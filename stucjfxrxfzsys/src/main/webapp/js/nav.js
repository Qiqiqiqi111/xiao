window.onload = function(){
    $(document).ready(function(){
        $("#defaultmenu").find("ul").find("li").each(function(){
            if($(this).find("a")[0].href==window.location){
                $(this).addClass("active");
            }else{
                $(this).removeClass("active");
            }

        })
    });
}