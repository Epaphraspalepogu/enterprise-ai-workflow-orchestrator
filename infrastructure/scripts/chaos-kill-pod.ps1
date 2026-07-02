param(
  [Parameter(Mandatory = $true)]
  [string]$Namespace,
  [Parameter(Mandatory = $true)]
  [string]$Selector
)

$ErrorActionPreference = "Stop"

$pod = kubectl get pod -n $Namespace -l $Selector -o jsonpath='{.items[0].metadata.name}'
if (-not $pod) {
  throw "No pod found for selector $Selector"
}

kubectl delete pod $pod -n $Namespace
Write-Host "Deleted pod: $pod"