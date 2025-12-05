package tarea.crisBack.modules.test.operacione;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tarea.crisBack.modules.test.operacione.dto.NumDTO;
import tarea.crisBack.utils.APIResponse;

@Service
public class OperacionesService {
    public ResponseEntity<APIResponse> suma(NumDTO dto){
        APIResponse body  = new APIResponse(
                "respuesta exitosa",
                dto.getNum1() + dto.getNum2(),
                HttpStatus.OK
        );
        return new ResponseEntity<>(body, body.getStatus());
    }
}
