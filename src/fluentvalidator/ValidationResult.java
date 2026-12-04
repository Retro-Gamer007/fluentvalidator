import java.util.ArrayList;
import java.util.List;
public class ValidationResult {
    private List<String> exceptionList = new ArrayList<>();

    
    public void addError(String mensaje){
        exceptionList.add(mensaje);
    }

    public boolean hasErrors(){
        if(exceptionList.isEmpty()){
            return false;
        }else{
            return true;
        }
        }

    public  List<String> getErrors(){
        return exceptionList;
    }
}

