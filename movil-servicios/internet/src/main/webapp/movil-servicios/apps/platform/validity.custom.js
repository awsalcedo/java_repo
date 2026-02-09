// First install the new output mode:
(function(){
    
    // We'll decide to install our custom output mode under the name 'custom':
    $.validity.outputs.custom = {
        
        // In this case, the start function will just reset the inputs:
        start:function(){

            /*$("input:text").parent().removeClass('validation-fail');
            $("input[type='date']").parent().removeClass('validation-fail');
            $("input[type='tel']").parent().removeClass('validation-fail');*/
            $("input").parent().removeClass('validation-fail');
            $("select").parent().removeClass('validation-fail');
            $("textarea").removeClass('validation-fail');
            $(".validation-msg").remove();
                
        },
        
        end:function(results) { 
        
            // If not valid and scrollTo is enabled, scroll the page to the first error.
            if (!results.valid && $.validity.settings.scrollTo) {
                location.hash = $(".fail:eq(0)").attr('id');
            }
            
        },
        
        // Our raise function will display the error and animate the text-box:
        raise:function($obj, msg){
            
            // Make the JavaScript alert box with the message:
            //alert(msg);
            
            // Animate the border of the text box:
            if($($obj).get(0).tagName == "TEXTAREA"){
                $obj.addClass('validation-fail');
                $obj.after('<div class="validation-msg">' + msg + '</div>');
                return;
            } else {
                $obj.parent().addClass('validation-fail');
            }
            $obj.parent().after('<div class="validation-msg">' + msg + '</div>');

            /*$obj
                .animate({ borderWidth: "10px" }, 1000)
                .css({borderColor:'red'})
                .addClass('fail');*/
                
        },
        
        // Our aggregate raise will just raise the error on the last input:
        raiseAggregate:function($obj, msg){ 
        
            //this.raise($($obj.get($obj.length - 1)), msg); 
            
        }
    };
})();