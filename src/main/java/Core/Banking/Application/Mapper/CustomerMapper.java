package Core.Banking.Application.Mapper;

import Core.Banking.Application.Dtos.CustomerCreateRequest;
import Core.Banking.Application.Dtos.CustomerInformationResponse;
import Core.Banking.Application.Dtos.CustomerResponse;
import Core.Banking.Application.Dtos.CustomerUpdateRequest;
import Core.Banking.Application.Models.Customer;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customerNumber", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "accounts", ignore = true)
    Customer toEntity(CustomerCreateRequest request);

    CustomerResponse toDto(Customer customer);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customerNumber", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "accounts", ignore = true)
    void updateCustomer(CustomerUpdateRequest request, @MappingTarget Customer customer);

    @Mapping(target = "customerNumber", source = "customerNumber")
    CustomerInformationResponse toInformationDto(Customer customer);

}
