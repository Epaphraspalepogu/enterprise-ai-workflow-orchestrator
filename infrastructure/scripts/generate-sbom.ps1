$ErrorActionPreference = "Stop"

if (-not (Get-Command syft -ErrorAction SilentlyContinue)) {
  throw "syft is required. Install from https://github.com/anchore/syft"
}

syft dir:. -o spdx-json=sbom.spdx.json
Write-Host "SBOM generated at sbom.spdx.json"