package su.yuk1chan.springsocks.service;

import org.hibernate.AssertionFailure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import su.yuk1chan.springsocks.dto.SocksDTO;
import su.yuk1chan.springsocks.entity.Socks;
import su.yuk1chan.springsocks.exceptions.NotFoundException;
import su.yuk1chan.springsocks.mapper.SocksMapper;
import su.yuk1chan.springsocks.repository.SocksRepository;
import su.yuk1chan.springsocks.services.SocksService;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class SocksServiceTest {
    @Autowired
    private SocksRepository socksRepository;

    @Autowired
    private SocksService socksService;

    @AfterEach
    void cleanData() {
        socksRepository.deleteAll();
    }

    @Test
    void addSocksSuccess() {
        SocksDTO socksDTO = new SocksDTO("red", 20);

        Socks result = socksService.addSocks(socksDTO);
        Long socksId = result.getId();
        assertThat(result).isEqualTo(socksRepository.findById(socksId)
                .orElseThrow(() -> new AssertionFailure("Не найдены носки id" + socksId))
        );
    }

    @Test
    void deleteSocksByIdSuccess() {
        Socks socks = socksRepository.save(
                Socks.builder()
                        .color("red")
                        .cottonPart(20)
                        .build()
        );
        socksService.deleteSocksById(socks.getId());

        assertFalse(socksRepository.existsById(socks.getId()));

    }

    @Test
    void deleteSocksByIdNotFoundSocksFail() {
        Long socksId = 1L;
        NotFoundException exception = assertThrows(NotFoundException.class, () -> socksService.deleteSocksById(socksId));

        assertEquals("Не найдены носки с id: " + socksId, exception.getMessage());
    }

    // ...
}
