package com.aws.dynamodb.entity;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

// @DynamoDbBean exige um construtor vazio e getters/setters (não usar record aqui)
@DynamoDbBean
public class UsuarioEntity {

    private String id;
    private String nome;
    private String email;

    public UsuarioEntity() {
    }

    public UsuarioEntity(String id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Marca "id" como a partition key da tabela (mesmo nome configurado no DynamoDB)
    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
