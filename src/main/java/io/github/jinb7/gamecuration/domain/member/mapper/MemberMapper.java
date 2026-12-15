package io.github.jinb7.gamecuration.domain.member.mapper;

import io.github.jinb7.gamecuration.domain.member.model.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

@Mapper
public interface MemberMapper {
    Optional<Member> findByProvider(@Param("provider") String provider,
                                    @Param("providerId") String providerId);
    void insert(Member member);

    Optional<Member> findById(@Param("id") Long id);
}
