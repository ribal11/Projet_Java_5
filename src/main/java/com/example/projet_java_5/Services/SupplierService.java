package com.example.projet_java_5.Services;

import com.example.projet_java_5.DTO.Categories.CategoryRequestDTO;
import com.example.projet_java_5.DTO.Categories.CategoryResponseDTO;
import com.example.projet_java_5.DTO.Suppliers.SupplierReponseDTO;
import com.example.projet_java_5.DTO.Suppliers.SupplierRequestDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Mappers.CategoryMapper;
import com.example.projet_java_5.Mappers.SupplierMapper;
import com.example.projet_java_5.Repositories.SupplierRepo;
import com.example.projet_java_5.entites.Category;
import com.example.projet_java_5.entites.Supplier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepo suppRepo;

    public SupplierService(SupplierRepo suppRepo) {
        this.suppRepo = suppRepo;
    }

    public List<SupplierReponseDTO> getALl() {
        return suppRepo.findAll().stream().map(SupplierMapper::toDTO).toList();
    }

    public SupplierReponseDTO getById(Long id) throws ResourceNotFoundException {
        Supplier supplier = suppRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier non trouvée : " + id));
        return SupplierMapper.toDTO(supplier);
    }

    public SupplierReponseDTO create(SupplierRequestDTO dto) {
        if (suppRepo.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Supplier déjà existante : " + dto.getName());
        }
        return SupplierMapper.toDTO(suppRepo.save(SupplierMapper.toEntity(dto)));
    }

    public SupplierReponseDTO update (long id, SupplierRequestDTO dto)  throws ResourceNotFoundException {
        Supplier supplier = suppRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier non trouvée : " + id));
        if(suppRepo.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Supplier déjà existante : " + dto.getName());
        }

        supplier.setEmail(dto.getEmail());
        supplier.setName(dto.getEmail());
        supplier.setPhone(dto.getPhone());
        suppRepo.save((supplier));
        return SupplierMapper.toDTO(supplier);
    }


    public void delete(Long id) throws ResourceNotFoundException {
        if (!suppRepo.existsById(id)) {
            throw new ResourceNotFoundException("Supplier non trouvée : " + id);
        }
        if (suppRepo.countProductsBySupplier(id) > 0) {
            throw new IllegalArgumentException(
                    "Impossible de supprimer : le Supplier contient encore des produits");
        }
        suppRepo.deleteById(id);
    }
}
