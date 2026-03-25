package com.algodrill.showcase.navigation

object ShowcaseRoute {
    const val HOME = "home"
    const val TOKENS = "tokens"
    const val TOKEN_DETAIL = "tokenDetail/{name}"
    const val ATOMS = "atoms"
    const val ATOM_DETAIL = "atomDetail/{name}"
    const val MOLECULES = "molecules"
    const val MOLECULE_DETAIL = "moleculeDetail/{name}"
    const val ORGANISMS = "organisms"
    const val ORGANISM_DETAIL = "organismDetail/{name}"

    fun tokenDetail(name: String) = "tokenDetail/$name"
    fun atomDetail(name: String) = "atomDetail/$name"
    fun moleculeDetail(name: String) = "moleculeDetail/$name"
    fun organismDetail(name: String) = "organismDetail/$name"

    fun titleFor(route: String?, name: String?): String = when (route) {
        HOME -> "ShowsFlow"
        TOKENS -> "Tokens"
        ATOMS -> "Atoms"
        MOLECULES -> "Molecules"
        ORGANISMS -> "Organisms"
        TOKEN_DETAIL, ATOM_DETAIL, MOLECULE_DETAIL, ORGANISM_DETAIL -> name ?: ""
        else -> "ShowsFlow"
    }
}
