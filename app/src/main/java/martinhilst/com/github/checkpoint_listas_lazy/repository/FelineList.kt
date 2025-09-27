package martinhilst.com.github.checkpoint_listas_lazy.repository

import martinhilst.com.github.checkpoint_listas_lazy.model.Feline

fun getAllFelines(): List<Feline> {
    return listOf(
        Feline(id = 1, name = "Guepardo", genus = "Acinonyx", discoveredYear = 1775),
        Feline(id = 2, name = "Puma", genus = "Puma", discoveredYear = 1771),
        Feline(id = 3, name = "Jaguatirica", genus = "Leopardus", discoveredYear = 1758),
        Feline(id = 4, name = "Lince-euroasiático", genus = "Lynx", discoveredYear = 1758),
        Feline(id = 5, name = "Caracal", genus = "Caracal", discoveredYear = 1776),
        Feline(id = 6, name = "Gato-de-pallas", genus = "Otocolobus", discoveredYear = 1776),
        Feline(id = 7, name = "Leopardo-nebuloso", genus = "Neofelis", discoveredYear = 1821),
        Feline(id = 8, name = "Gato-leopardo", genus = "Prionailurus", discoveredYear = 1792),
        Feline(id = 9, name = "Serval", genus = "Leptailurus", discoveredYear = 1776),
        Feline(id = 10, name = "Jaguarundi", genus = "Herpailurus", discoveredYear = 1803),
        Feline(id = 11, name = "Leão", genus = "Panthera", discoveredYear = 1758)
    )
}

fun getFelinesByGenus(genus: String): List<Feline> {
    return getAllFelines().filter {
        it.genus.startsWith(prefix = genus, ignoreCase = true)
    }
}