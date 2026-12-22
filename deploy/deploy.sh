#!/usr/bin/env bash
set -euo pipefail   # 중간에 하나라도 실패하면 멈추기

export HOME=/root
export IMAGE_TAG="$1"   # GitHub Actions가 넘겨준 커밋 SHA
REGISTRY=011550653770.dkr.ecr.ap-northeast-2.amazonaws.com

cd /opt/bonfire

# 1. ECR 로그인
aws ecr get-login-password --region ap-northeast-2 \
  | docker login --username AWS --password-stdin "$REGISTRY"

# 2. 새 이미지 받기
docker compose pull --quiet

# 3. 컨테이너 교체하고, 정상으로 뜰 때까지 기다리기
docker compose up -d --wait --wait-timeout 180

# 4. 안 쓰는 옛날 이미지 삭제
docker image prune -af