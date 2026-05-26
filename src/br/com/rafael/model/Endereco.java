package br.com.rafael.model;

public record Endereco(String cep, String logradouro, String complemento, String bairro, String localidade,
                       String estado, boolean erro) {
    @Override
    public String toString() {
        return """
               
               ================ ENDEREÇO ENCONTRADO ================
               CEP:         %s
               Rua:         %s
               Complemento: %s
               Bairro:      %s
               Cidade:      %s
               Estado:      %s
               =====================================================""".formatted(
                cep != null ? cep : "Não informado",
                logradouro != null ? logradouro : "Não informada",
                complemento != null && !complemento.isBlank() ? complemento : "Nenhum",
                bairro != null ? bairro : "Não informado",
                localidade != null ? localidade : "Não informada",
                estado != null ? estado : "Não informado"
        );
    }
}

