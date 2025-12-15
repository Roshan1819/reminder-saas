param(
    [string]$path
)
$b = [System.IO.File]::ReadAllBytes($path)
if ($b.Length -ge 3 -and $b[0] -eq 0xEF -and $b[1] -eq 0xBB -and $b[2] -eq 0xBF) {
    $nb = $b[3..($b.Length - 1)]
    [System.IO.File]::WriteAllBytes($path, $nb)
    Write-Output "STRIPPED $path"
} else {
    Write-Output "NO_BOM $path"
}
