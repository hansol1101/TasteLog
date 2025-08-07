package com.ohgiraffers.tastelog.global.config;

import com.ohgiraffers.tastelog.domain.member.entity.User;
import com.ohgiraffers.tastelog.domain.member.repository.UserRepository;
import com.ohgiraffers.tastelog.domain.restaurant.entity.Restaurant;
import com.ohgiraffers.tastelog.domain.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // 테스트용 사용자 생성 (ID=1)
        if (userRepository.findById(1L).isEmpty()) {
            User testUser = User.builder()
                    .email("test@example.com")
                    .username("testuser")
                    .password(passwordEncoder.encode("password123"))
                    .bio("테스트용 사용자입니다.")
                    .build();
            
            userRepository.save(testUser);
            System.out.println("테스트용 사용자 생성 완료: test@example.com / password123");
        }

        // 테스트용 레스토랑 생성
        if (restaurantRepository.findById(1L).isEmpty()) {
            Restaurant restaurant1 = Restaurant.builder()
                    .name("돈까스 명가")
                    .address("서울 강남구 역삼동 123-45")
                    .roadAddress("서울 강남구 테헤란로 152")
                    .phone("02-1234-5678")
                    .category("일식")
                    .latitude(new BigDecimal("37.5665"))
                    .longitude(new BigDecimal("126.9780"))
                    .kakaoPlaceId("12345")
                    .kakaoPlaceUrl("https://place.map.kakao.com/12345")
                    .build();
            
            Restaurant restaurant2 = Restaurant.builder()
                    .name("프리미엄 돈까스")
                    .address("서울 강남구 논현동 456-78")
                    .roadAddress("서울 강남구 강남대로 234")
                    .phone("02-2345-6789")
                    .category("일식")
                    .latitude(new BigDecimal("37.5640"))
                    .longitude(new BigDecimal("127.0250"))
                    .kakaoPlaceId("23456")
                    .kakaoPlaceUrl("https://place.map.kakao.com/23456")
                    .build();
            
            Restaurant restaurant3 = Restaurant.builder()
                    .name("전통 돈까스")
                    .address("서울 강남구 삼성동 789-01")
                    .roadAddress("서울 강남구 봉은사로 345")
                    .phone("02-3456-7890")
                    .category("일식")
                    .latitude(new BigDecimal("37.5133"))
                    .longitude(new BigDecimal("127.0592"))
                    .kakaoPlaceId("34567")
                    .kakaoPlaceUrl("https://place.map.kakao.com/34567")
                    .build();

            restaurantRepository.save(restaurant1);
            restaurantRepository.save(restaurant2);
            restaurantRepository.save(restaurant3);
            
            System.out.println("테스트용 레스토랑 3개 생성 완료");
        }
    }
}