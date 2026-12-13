package br.com.menezes.financas_app.usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class UsuarioCriadoRequestDTO {

    @NotBlank(message = "O nome do usuário não pode estar em branco")
    private String nomeUsuario;

    @Email(message = "Informe um email válido")
    private String email;

    @Length(message = "A senha deve conter no mínimo 6 caracteres", min = 6)
    private String senha;
}
