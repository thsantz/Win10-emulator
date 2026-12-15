package com.thsantz.win10emulator

/**
 * Boundary between the Android UI and the native virtualization backend.
 *
 * The QEMU implementation is intentionally not provided yet. Keeping this
 * contract separate allows the UI and VM configuration to evolve without
 * pretending that a VM can already be started.
 */
interface VirtualMachineEngine {
    val isAvailable: Boolean

    suspend fun inspectRuntime(): EngineStatus
}

data class EngineStatus(
    val available: Boolean,
    val engineName: String,
    val detail: String
)

class UnavailableVirtualMachineEngine : VirtualMachineEngine {
    override val isAvailable: Boolean = false

    override suspend fun inspectRuntime(): EngineStatus = EngineStatus(
        available = false,
        engineName = "QEMU",
        detail = "O mecanismo QEMU ainda não foi integrado a este aplicativo."
    )
}
