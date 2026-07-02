package kubernetes.admission

deny[msg] {
  input.request.kind.kind == "Pod"
  some c
  image := input.request.object.spec.containers[c].image
  endswith(image, ":latest")
  msg := sprintf("container %s uses mutable latest tag", [input.request.object.spec.containers[c].name])
}