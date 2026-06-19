import SwiftUI

/// Resolves an `AXExample` to its accessible implementation.
///
/// A `@ViewBuilder` switch keeps every branch a concrete type, so we never need
/// `AnyView`.
struct AccessibleDemo: View {
    let example: AXExample

    @ViewBuilder
    var body: some View {
        switch example {
        case .form: FormAccessible()
        case .mediaList: MediaListAccessible()
        case .customControl: CustomControlAccessible()
        case .slider: SliderAccessible()
        case .customSlider: CustomSliderAccessible()
        case .link: LinkAccessible()
        case .iconButton: IconButtonAccessible()
        case .colorOnly: ColorOnlyAccessible()
        case .colorContrast: ColorContrastAccessible()
        case .dynamicType: DynamicTypeAccessible()
        case .grouping: GroupingAccessible()
        case .heading: HeadingAccessible()
        case .hitTarget: HitTargetAccessible()
        case .toggleState: ToggleStateAccessible()
        case .decorativeImage: DecorativeImageAccessible()
        case .announcement: AnnouncementAccessible()
        case .backButton: BackButtonAccessible()
        case .reduceMotion: ReduceMotionAccessible()
        case .gestureOnly: GestureOnlyAccessible()
        case .captions: CaptionsAccessible()
        case .flashing: FlashingAccessible()
        case .keyboardFocus: KeyboardFocusAccessible()
        case .radioGroup: RadioGroupAccessible()
        case .disabledState: DisabledStateAccessible()
        case .tabs: TabsAccessible()
        case .informativeImage: InformativeImageAccessible()
        }
    }
}
