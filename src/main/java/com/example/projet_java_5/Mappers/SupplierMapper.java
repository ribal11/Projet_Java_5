package com.example.projet_java_5.Mappers;

import com.example.projet_java_5.DTO.Suppliers.SupplierReponseDTO;
import com.example.projet_java_5.DTO.Suppliers.SupplierRequestDTO;
import com.example.projet_java_5.entites.Supplier;

public class SupplierMapper {
    public static Supplier toEntity(SupplierRequestDTO dto) {
        if (dto == null) return null;
        return new Supplier(dto.getName(),dto.getEmail(), dto.getPhone());
    }

    public static SupplierReponseDTO toDTO(Supplier supp) {
        if (supp == null) return null;
        return new SupplierReponseDTO(supp.getId(),supp.getName(),supp.getEmail(),supp.getEmail());
    }
}
