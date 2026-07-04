package com.aws.dynamodb.repository;

import com.aws.dynamodb.entity.UsuarioEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository {

    private final DynamoDbTable<UsuarioEntity> table;

    public UsuarioRepository(
            DynamoDbEnhancedClient enhancedClient,
            @Value("${aws.dynamodb.table-name:dynamodb-table-aws}") String tableName
    ) {
        this.table = enhancedClient.table(tableName, TableSchema.fromBean(UsuarioEntity.class));
    }

    public UsuarioEntity save(UsuarioEntity usuario) {
        table.putItem(usuario);
        return usuario;
    }

    public UsuarioEntity findById(String id) {
        return table.getItem(Key.builder().partitionValue(id).build());
    }

    public List<UsuarioEntity> findAll() {
        List<UsuarioEntity> usuarios = new ArrayList<>();
        table.scan().items().forEach(usuarios::add);
        return usuarios;
    }

    public void deleteById(String id) {
        table.deleteItem(Key.builder().partitionValue(id).build());
    }
}