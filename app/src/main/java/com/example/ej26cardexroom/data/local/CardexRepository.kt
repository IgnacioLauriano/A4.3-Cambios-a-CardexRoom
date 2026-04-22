package com.example.ej26cardexroom.data.local

import kotlinx.coroutines.flow.Flow

class CardexRepository(
    private val materiaDao: MateriaDao,
    private val cardexDao: CardexDao
) {

    val materias: Flow<List<MateriaEntity>> = materiaDao.getAllMaterias()
    val materiasFaltantes: Flow<List<MateriaEntity>> = materiaDao.getMateriasFaltantes()
    val creditosAprobados: Flow<Int> = cardexDao.getCreditosAprobados()
    val promedio: Flow<Double> = cardexDao.getPromedio()

    fun getRegistros(): Flow<List<CardexDetalle>> = cardexDao.getAllDetalles()

    fun getRegistrosBySemestre(semestre: Int): Flow<List<CardexDetalle>> =
        cardexDao.getDetallesBySemestre(semestre)

    suspend fun insertRegistro(registro: CardexEntity) = cardexDao.insert(registro)
    suspend fun updateRegistro(registro: CardexEntity) = cardexDao.update(registro)
    suspend fun deleteRegistro(registro: CardexEntity) = cardexDao.delete(registro)
    suspend fun getRegistroById(id: Int) = cardexDao.getById(id)

    suspend fun seedMateriasSiNecesario() {
        if (materiaDao.countMaterias() == 0) {
            materiaDao.insertAll(
                listOf(
                    // AGOSTO-DICIEMBRE/2022 (Semestre 1)
                    MateriaEntity("ACF0901", "CALC.DIFER.", 5, 1),
                    MateriaEntity("AED1285", "FUND. DE PROG.", 5, 1),
                    MateriaEntity("ACA0907", "TALL.DE ETICA", 4, 1),
                    MateriaEntity("AEF1041", "MAT.DISCRETAS", 5, 1),
                    MateriaEntity("SCH1024", "TALL.ADMON.", 4, 1),
                    MateriaEntity("ACC0906", "FUND.INVEST.", 4, 1),

                    // ENERO-JUNIO/2023 (Semestre 2)
                    MateriaEntity("ACF0902", "CALC.INTEGRAL", 5, 2),
                    MateriaEntity("AED1286", "PROG. ORIEN. A OBJ.", 5, 2),
                    MateriaEntity("AEC1008", "CONTAB.FINANC.", 4, 2),
                    MateriaEntity("AEC1058", "QUIMICA", 4, 2),
                    MateriaEntity("ACF0903", "ALG.LINEAL", 5, 2),
                    MateriaEntity("SCF1006", "FISICA GRAL.", 5, 2),
                    MateriaEntity("ACD0908", "DESARROLLO SUSTENTABLE", 5, 2),

                    // AGOSTO-DICIEMBRE/2023 (Semestre 3)
                    MateriaEntity("ACF0904", "CALC.VECTORIAL", 5, 3),
                    MateriaEntity("AED1026", "EST.DATOS", 5, 3),
                    MateriaEntity("SCA1026", "TALLER DE SIST.OPERA", 4, 3),
                    MateriaEntity("SCC1013", "INV.DE OPERAC.", 4, 3),
                    MateriaEntity("AEF1031", "FUND.BASES.DATOS", 5, 3),
                    MateriaEntity("SCD1018", "PRINC.ELEC.APLIC.DIG", 5, 3),
                    MateriaEntity("AEF1052", "PROB.Y ESTAD.", 5, 3),

                    // ENERO-JUNIO/2024 (Semestre 4)
                    MateriaEntity("ACF0905", "ECUAC.DIFER.", 5, 4),
                    MateriaEntity("SCC1017", "METOD.NUMERICOS", 4, 4),
                    MateriaEntity("SCD1027", "TOP.AVANZ.DE PROG.", 5, 4),
                    MateriaEntity("SCA1025", "TALLER.BASES.DATOS", 4, 4),
                    MateriaEntity("SCD1022", "SIMULACION", 5, 4),
                    MateriaEntity("SCD1003", "ARQ.DE COMPUTADORAS", 5, 4),
                    MateriaEntity("AEC1034", "FUND. DE TELEC.", 4, 4),

                    // AGOSTO-DICIEMBRE/2024 (Semestre 5)
                    MateriaEntity("AEB1055", "PROG. WEB", 5, 5),
                    MateriaEntity("SCD1021", "REDES DE COMP.", 5, 5),
                    MateriaEntity("AEC1061", "SIST.OPERATIVOS", 4, 5),
                    MateriaEntity("SCC1007", "FUND. DE. ING. SOFT.", 4, 5),
                    MateriaEntity("SCB1001", "ADMON.BASE D.", 5, 5),
                    MateriaEntity("SCD1015", "LENG.Y AUTOM.I", 5, 5),

                    // ENERO-JUNIO/2025 (Semestre 6)
                    MateriaEntity("50", "ACTIVIDADES COMPLEMENTARIAS", 5, 6),
                    MateriaEntity("SCD1016", "LENGUAJES Y AUT, II", 5, 6),
                    MateriaEntity("SCD1004", "CONM.ENRUT.RED.DATOS", 5, 6),
                    MateriaEntity("SCC1005", "CULT.EMPRES.", 4, 6),
                    MateriaEntity("SCD1011", "ING.DE SOFTWARE", 5, 6),
                    MateriaEntity("SCC1014", "LENGUAJES DE INTERFAZ", 4, 6),
                    MateriaEntity("SCC1010", "GRAFICACION", 4, 6),

                    // AGOSTO-DICIEMBRE/2025 (Semestre 7)
                    MateriaEntity("ACA0909", "TALL.INVEST.I", 4, 7),
                    MateriaEntity("SCA1002", "ADMON.DE REDES", 4, 7),
                    MateriaEntity("SCC-1019", "PROG. LOG. Y FUNCIONAL", 4, 7),
                    MateriaEntity("SCC1023", "SISTEMAS PROGR.", 4, 7),
                    MateriaEntity("SCG1009", "GEST. PROY.SOFT.", 6, 7),
                    MateriaEntity("WMD-2301", "PRO. PROY. Y PLNS. TECNOLOGICOS", 5, 7),
                    MateriaEntity("WMD-2302", "E-BUSINESS", 5, 7)
                )
            )
        }
    }
}