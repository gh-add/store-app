set -a
source .env
set +a

docker run \
  --rm \
  --env-file .env \
  --network store-net -p "${PORT:-8080}:${PORT:-8080}" \
  demo:1.0