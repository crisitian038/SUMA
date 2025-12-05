package tarea.crisBack.modules.test.operacione;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tarea.crisBack.modules.test.operacione.dto.NumDTO;
import tarea.crisBack.utils.APIResponse;

@RestController
@RequestMapping("/api-cal")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class OperacionesController {
    private final OperacionesService operacionesService;
    @PostMapping("/suma")
    public ResponseEntity<APIResponse> suma(@RequestBody NumDTO dto) {
        return operacionesService.suma(dto);
    }
}
