# Create: Sulfuric Resonance

**Sulfur chemistry. Thermochemical power. Industrial automation.**

Create: Sulfuric Resonance is an industrial addon for Create that expands factory automation through sulfur processing, chemical refinement, heat-driven machinery, thermochemical networks, and reusable block logistics.

Build interconnected production lines, distribute heat and rotational power, process block cargo on moving belts, and take your industrial machinery aboard Create trains and SABLE airships.

## Latest Release — 0.7.1

### Optimization & Stability

Version 0.7.1 is a focused maintenance release following **Moving With Purpose**, improving the computational efficiency of existing thermochemical infrastructure without introducing new machines or progression requirements.

- Reduced redundant combustion belt heat-interface searches.
- Reduced temporary memory allocation during thermochemical network traversal.
- Introduced per-tick combustion belt component discovery caching.
- Optimized inherited combustion belt heat-source lookups.
- Updated Netty, Guava, and failureaccess dependency resolution in the build and development environment.
- Expanded dependency security verification.

[View all releases](https://github.com/HelpfulMishk03/Create_Sulfuric_Resonance/releases) · [Full changelog](src/CHANGELOG.md)

## Core Features

### Thermochemical Power

Build heat-driven industrial infrastructure around the **Molten Rotor Furnace**, distributing thermal energy and rotational power throughout your factory.

- Molten Rotor Furnace
- Thermal Battery
- Thermal Link Drive
- Thermal Relay Switch
- Thermochemical conduits and network infrastructure
- Thermal gauges and process monitoring
- Rotor Weather Shrouding

Thermal Batteries can provide rotation to ordinary Create shafts or operate independently as heat storage.

### Sulfur Chemistry & Industrial Processing

Develop interconnected chemical production lines using specialized machinery for burning, refining, chemical reactions, and material processing.

- Sulfur Burner
- Catalyst Bed
- Sulfuric Resonance Chamber
- Rotary Leacher
- Ash Ceramic Crucible
- Precision Spritzer
- Combustion Belt

Produce and consume Sulfuric Acid, manage thermal requirements, and integrate chemical processing into existing Create factories.

### Reusable Block Logistics

**Block Caddies**, introduced in 0.7.0, allow blocks to travel through Create factories as reusable cargo.

Load Caddies by hand or with Use-mode Deployers, transport them along belts, park empty Caddies on Depots, and process their cargo using supported machinery.

- Preserved block states and orientation where available.
- Support for multipart block shapes.
- Visible cargo in inventories and on belts.
- Shape-based selection and collision for supported cargo.
- Decorative displays for blocks and ordinary items.
- Accessible inventories for supported chest and shulker cargo.

Sneak-right-click supported storage cargo to access its inventory without unloading the block.

### Continuous Block Processing

Process Caddy cargo using supported Create and CSR machinery:

- Mechanical Presses
- Mechanical Saws
- Spouts
- Encased Fans
- Deployers
- Combustion Belts
- Precision Spritzers

Caddies travel naturally with the belt, wait at valid processing points, and continue after processing completes.

Precision Spritzers respect the required number of spray contacts, while Combustion Belts transform cargo as it continues moving through the heated processing line.

### Automated Cargo Separation

The **Scraper** separates ordinary block cargo from reusable Caddies and routes extracted cargo into connected storage.

- Collects empty Caddies.
- Extracts supported ordinary block cargo.
- Preserves loaded storage cargo.
- Allows ordinary belt items to pass through.
- Waits when connected storage cannot accept the complete output.

Use Scrapers to construct continuous production lines and reusable Caddy circulation systems.

### Mobile Industrial Infrastructure

Expanded compatibility with Create contraptions and SABLE allows supported industrial machinery to operate beyond stationary factories.

Mobile-world support includes:

- Thermochemical machinery and networks.
- Thermal energy and rotational power.
- Processing machinery.
- Controls and monitoring.
- Block cargo collision.
- Mobile Ember Lamp illumination.

Ember Lamp brightness follows the linked Molten Rotor Furnace's heat tier, including supported mobile environments.

### Construction & Decoration

Expand your industrial builds with specialized construction materials and decorative blocks, including:

- Resonant Iron, Copper, and Gold Bars.
- Framed Ashesil and Tempered Ashesil.
- Connected industrial glass and panes.
- Industrial lighting.
- Decorative Block Caddy displays.

### In-Game Documentation

Integrated **Ponder tutorials** explain machinery, thermal infrastructure, and factory processes directly in-game.

Learn how to load and process Block Caddies, operate Scrapers, use Precision Spritzers, and construct thermochemical production systems.

**JEI and EMI** provide recipe lookup for supported processing machinery.

## Getting Started

1. Establish your sulfur processing infrastructure.
2. Build a Molten Rotor Furnace and connect your thermochemical machinery.
3. Develop production lines for chemical refinement and Sulfuric Acid processing.
4. Introduce Thermal Batteries, Link Drives, and Relay Switches to distribute heat and power.
5. Use Block Caddies and supported processing machines to automate block logistics.
6. Consult the in-game Ponder tutorials and recipe viewer for machine-specific requirements.

## Compatibility

| Component | Requirement |
|---|---|
| Minecraft | 1.21.1 |
| Mod loader | NeoForge 21.1.238 or later |
| Create | 6.0.7 or later |
| Java | 21 |
| JEI | Optional |
| EMI | Optional |
| SABLE | Supported integration |

### Current Development Targets

| Component | Version |
|---|---|
| NeoForge | 21.1.259 |
| Create | 6.0.10-281 |

Install compatible versions of NeoForge and Create before placing Sulfuric Resonance in your `mods` directory.

SABLE functionality depends on the installed supporting mods. Avoid combining incompatible versions of Create, NeoForge, or Sulfuric Resonance.

## Languages

Sulfuric Resonance supports ten localizations:

- English (US)
- English (UK)
- German
- Spanish
- French
- Brazilian Portuguese
- Italian
- Russian
- Simplified Chinese
- Polish

## Downloads

Download official releases from:

- [Modrinth](https://modrinth.com/mod/create-sulfuric-resonance)
- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-sulfuric-resonance)
- [GitHub Releases](https://github.com/HelpfulMishk03/Create_Sulfuric_Resonance/releases)

## Development & Support

Sulfuric Resonance is actively developed, with continued attention to industrial functionality, performance, compatibility, stability, and maintainability.

- [Changelog](src/CHANGELOG.md)
- [Report a bug or request a feature](https://github.com/HelpfulMishk03/Create_Sulfuric_Resonance/issues)
- [Security policy](SECURITY.md)
- [Support development on Ko-fi](https://ko-fi.com/hxneyl)

When reporting an issue, include your Minecraft, NeoForge, Create, and Sulfuric Resonance versions, alongside relevant logs and reproduction steps.

## About

Create: Sulfuric Resonance extends the industrial possibilities of Create through sulfur chemistry, thermal engineering, chemical refinement, and interconnected factory automation.

Developed by Hxney (Ł).

---

**Create: Sulfuric Resonance — All Rights Reserved.**
