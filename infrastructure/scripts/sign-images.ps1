param(
  [Parameter(Mandatory = $true)]
  [string]$Image
)

$ErrorActionPreference = "Stop"

if (-not (Get-Command cosign -ErrorAction SilentlyContinue)) {
  throw "cosign is required. Install from https://github.com/sigstore/cosign"
}

cosign sign --yes $Image
Write-Host "Signed image: $Image"