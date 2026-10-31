package kamil.dev.orderservice.domain.db;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import kamil.dev.api.http.order.OrderCreateDTO;
import kamil.dev.api.http.order.OrderDTO;

/**
 * OrderEntityMapper
 */
@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderEntityMapper {

    OrderEntity toEntity(OrderCreateDTO orderDTO);

    @AfterMapping
    default void linkOrderItemEntities(@MappingTarget OrderEntity orderEntity) {
        orderEntity
                .getOrderItems()
                .forEach(orderItemEntity -> orderItemEntity.setOrder(orderEntity));
    }

    OrderDTO toOrderDTO(OrderEntity orderEntity);

}
