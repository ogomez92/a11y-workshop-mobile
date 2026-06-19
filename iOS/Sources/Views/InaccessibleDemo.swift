import SwiftUI

/// Resolves an `AXExample` to its **intentionally inaccessible** implementation.
///
/// Everything here breaks accessibility on purpose to demonstrate the contrast.
/// The `⚠️` comments in each example mark the anti-patterns.
struct InaccessibleDemo: View {
    let example: AXExample

    @ViewBuilder
    var body: some View {
        switch example {
        case .form: FormInaccessible()
        case .mediaList: MediaListInaccessible()
        case .customControl: CustomControlInaccessible()
        case .slider: SliderInaccessible()
        case .customSlider: CustomSliderInaccessible()
        case .link: LinkInaccessible()
        case .iconButton: IconButtonInaccessible()
        case .colorOnly: ColorOnlyInaccessible()
        case .colorContrast: ColorContrastInaccessible()
        case .dynamicType: DynamicTypeInaccessible()
        case .grouping: GroupingInaccessible()
        case .heading: HeadingInaccessible()
        case .hitTarget: HitTargetInaccessible()
        case .toggleState: ToggleStateInaccessible()
        case .decorativeImage: DecorativeImageInaccessible()
        case .announcement: AnnouncementInaccessible()
        case .backButton: BackButtonInaccessible()
        case .reduceMotion: ReduceMotionInaccessible()
        case .gestureOnly: GestureOnlyInaccessible()
        case .captions: CaptionsInaccessible()
        case .flashing: FlashingInaccessible()
        case .keyboardFocus: KeyboardFocusInaccessible()
        case .radioGroup: RadioGroupInaccessible()
        case .disabledState: DisabledStateInaccessible()
        case .tabs: TabsInaccessible()
        case .informativeImage: InformativeImageInaccessible()
        }
    }
}
