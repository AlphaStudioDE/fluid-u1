<div align="center">

# Fluid for Snapmaker U1

**A new touchscreen experience for the four-toolhead printer you already own.**

[**Download Fluid**](https://github.com/jarczakpawel/fluid-u1/releases/latest) · [**Install in a few steps**](#install-fluid) · [**Watch Fluid in action**](#fluid-in-action)

<p>
  <img src="docs/media/home.png" width="480" alt="Fluid Home with all four toolheads, temperature and filament status">
</p>

</div>

Fluid puts the things you reach for every day on the printer itself. See which tool is active, check the material before you start, and follow the print as it takes shape. The interface still runs on the U1's own touchscreen. The Mali-G52 powers 3D views, and Fluid synchronizes screen updates for smoother scrolling and transitions.

## Install Fluid

**Fluid 1.0.16 targets the Snapmaker U1 on stock firmware 2.2.0.262.** Check **Settings → About → Firmware Version** before you start. If you're still on an older stock release, use the [Snapmaker firmware notes](https://wiki.snapmaker.com/en/snapmaker_u1/firmware/release_notes) to find the required OEM update. If you already run another custom firmware, follow its instructions for returning to stock before installing Fluid.

### Which file do I need?

Open [GitHub Releases](https://github.com/jarczakpawel/fluid-u1/releases/latest) and expand **Assets**.

| How you want to install | Pick this asset |
| --- | --- |
| **USB drive** | `Fluid-AIO-v…-gpu.bin` |
| **Windows x64, portable** | `Fluid-SSH-Installer-v…-windows-x86_64.exe` |
| **Windows x64, with a Start menu entry** | `Fluid-SSH-Setup-…-x64.exe` |
| **Linux x86_64** | `Fluid-SSH-Installer-…-x86_64.AppImage` or `fluid-ssh-installer_…_amd64.deb` |

Use the **All-in-One .bin** as the printer update file. The SSH app can download that image for you. The BIN Builder, component archives and manifests are for building or servicing releases. The `.sha256` files are for checking downloads.

### Option A · USB drive

1. Download the All-in-One `.bin` for your firmware base. You can compare its SHA-256 with the accompanying `.bin.sha256`.
2. Copy the `.bin` to the root of a USB drive without extracting it, then plug the drive into the U1.
3. With the printer idle, open **Settings → About → Firmware Version → Local Update**.
4. Select the **Fluid** `.bin`, confirm the update and leave the printer powered until it has restarted and Fluid is running.

[Snapmaker's Local Update instructions](https://wiki.snapmaker.com/en/snapmaker_u1/firmware_update_procedure)

### Option B · SSH installer

1. Open the installer on a computer connected to the same local network as your U1. On Linux, make the AppImage executable before opening it.
2. Choose a Fluid release and select your printer. If discovery cannot find it, enter the IP shown in the printer's network settings.
3. If prompted, enable SSH/root access on the printer, enter its credentials and verify the host fingerprint. Confirm the installation when the wizard is ready.
4. If the wizard stages the image for manual installation, finish from **Local Update** on the printer.

### Updating Fluid later

Open the firmware update page on the printer to check for compatible Fluid releases. You can also use a USB drive with the matching All-in-One image. Keep the printer powered until the update and restart are complete.

## Fluid in action

These clips show Fluid in use on a Snapmaker U1. Some are sped up to show the full interaction in a short loop.

| Browse the four toolheads | Change the look of Fluid |
| --- | --- |
| <img src="docs/media/toolheads.gif" width="420" alt="The full Fluid Home screen follows the selected toolhead and updates its filament and temperature cards"> | <img src="docs/media/appearance.gif" width="420" alt="Dragging the accent color slider changes the color preview in Fluid settings"> |

| Pan and zoom the 3D bed mesh | Rotate the model and scrub its layers |
| --- | --- |
| <a href="docs/media/bed-mesh.png"><img src="docs/media/bed-mesh-in-motion.gif" width="420" alt="A measured 3D bed mesh moves and zooms in response to touch controls"></a> | <img src="docs/media/gcode-3d.gif" width="420" alt="The G-code Viewer rotates a Fluid nameplate and switches between the finished surface and earlier infill layers"> |

| Follow the nozzle in Live 3D | Preview full-screen alerts |
| --- | --- |
| <img src="docs/media/live-3d.gif" width="420" alt="During a print, the nozzle marker moves and the rendered first layer fills in behind it"> | <img src="docs/media/alarm-preview.gif" width="420" alt="Previewing the horn and bell full-screen alert animations in Fluid settings"> |

## On the printer

- **Before you print.** See all four toolheads together, review material and color against the job, and inspect G-code layers or a 3D preview.
- **While it prints.** Follow the active tool and the print's progress. Fluid Live 3D visualizes the moving nozzle and the path being laid down. Exclude an individual object when the job supports object exclusion.
- **At the machine or across the room.** Pair Fluid Remote on your local network to view the touchscreen from a phone or computer. Choose **View only** or enable **Control** on the printer.
- **Between jobs.** Inspect the bed mesh, work with files from local storage, USB or FTP, and adjust brightness, night mode and the screen's appearance. The touchscreen and Remote offer 30 languages.

<details>
<summary><strong>Print screen, 2D layer preview and Fluid Remote</strong></summary>
<br>
<img src="docs/media/print.png" width="375" alt="Fluid print screen with model thumbnail, toolhead temperatures and print controls">
<img src="docs/media/layers.png" width="375" alt="Fluid G-code layer preview with a layer slider">
<img src="docs/media/remote.png" width="375" alt="Fluid Remote panel with View only and Control modes">
</details>

## Fluid Labs and the community

Fluid Labs is where the touchscreen branches out. Explore audio alerts and internet radio with compatible audio hardware, screen recording and timelapse tools, and experiments like Voice and Video. Some features require a compatible accessory, network access or a separate runtime.

The on-screen add-on catalog brings Bespok3D and compatible integrations into Fluid. [PrismFlow](https://github.com/AlphaStudioDE/PrismFlow), [U1 Audio](https://github.com/AlphaStudioDE/U1-Audio) and [SnapHeater U1](https://github.com/AlphaStudioDE/SnapHeater-U1) are separate projects with their own setup instructions.

And yes, the U1 can run Doom. The Games launcher takes separate USB packages, including [Doom 3](https://github.com/AlphaStudioDE/Doom-3-Fluid-U1), [Quake III](https://github.com/AlphaStudioDE/Quake-III-Fluid-U1) and [Retro Games](https://github.com/AlphaStudioDE/Retro-Games-Fluid-U1). Check each package for controller and game-data requirements.

## Feedback

[Open an issue](https://github.com/jarczakpawel/fluid-u1/issues/new) with your Fluid version from **About Fluid**, the U1 firmware version, and the steps that reproduce the problem. A photo or short clip of the screen helps with visual and touch issues.

Created by **Paweł Jarczak** and **Damian Borkowski**. Fluid is an independent community project for the Snapmaker U1.
