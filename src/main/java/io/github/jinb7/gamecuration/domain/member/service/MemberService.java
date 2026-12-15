package io.github.jinb7.gamecuration.domain.member.service;

import io.github.jinb7.gamecuration.domain.member.dto.MemberResponse;
import io.github.jinb7.gamecuration.domain.member.mapper.MemberMapper;
import io.github.jinb7.gamecuration.domain.member.model.Member;
import io.github.jinb7.gamecuration.global.exception.BusinessException;
import io.github.jinb7.gamecuration.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberMapper memberMapper;

    public MemberResponse getMember(Long memberId) {
        Member member = memberMapper.findById(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));
        return MemberResponse.from(member);
    }
}
