import Foundation

/// Every component demonstrated in the workshop.
///
/// Each case carries the metadata shown in the master list, the set of user
/// groups it affects, and the teaching content shown on its explanation screen.
/// The actual accessible / inaccessible views are produced by `AccessibleDemo`
/// and `InaccessibleDemo`, which switch over these cases — keeping us free of
/// `AnyView`.
enum AXExample: String, CaseIterable, Identifiable, Hashable {
    case form
    case mediaList
    case customControl
    case slider
    case customSlider
    case link
    case iconButton
    case colorOnly
    case colorContrast
    case dynamicType
    case grouping
    case heading
    case hitTarget
    case toggleState
    case decorativeImage
    case announcement
    case backButton
    case reduceMotion
    case gestureOnly
    case captions
    case flashing
    case keyboardFocus
    case radioGroup
    case disabledState
    case tabs
    case informativeImage

    var id: String { rawValue }

    var title: String {
        switch self {
        case .form: "Form"
        case .mediaList: "Media list (scroll)"
        case .customControl: "Custom control"
        case .slider: "Slider"
        case .customSlider: "Custom slider, done right"
        case .link: "Links in text"
        case .iconButton: "Icon-only buttons"
        case .colorOnly: "Status by colour only"
        case .colorContrast: "Colour contrast"
        case .dynamicType: "Dynamic Type"
        case .grouping: "Grouping a card"
        case .heading: "Headings"
        case .hitTarget: "Tap target size"
        case .toggleState: "Custom toggle / checkbox"
        case .decorativeImage: "Decorative images"
        case .announcement: "Announcing changes"
        case .backButton: "Back / dismiss button"
        case .reduceMotion: "Reduce Motion"
        case .gestureOnly: "Gesture-only actions"
        case .captions: "Media captions"
        case .flashing: "Flashing content"
        case .keyboardFocus: "Keyboard & focus order"
        case .radioGroup: "Radio button group"
        case .disabledState: "Disabled controls"
        case .tabs: "Tabs / segmented control"
        case .informativeImage: "Informative images"
        }
    }

    var subtitle: String {
        switch self {
        case .form: "Labels, checkbox, submit"
        case .mediaList: "“Tap to play” × N, unlabelled"
        case .customControl: "Tappable text with no role"
        case .slider: "Adjustable value"
        case .customSlider: "Drag-only made adjustable"
        case .link: "Tappable text vs real links"
        case .iconButton: "Icons with no label"
        case .colorOnly: "Red / green dots"
        case .colorContrast: "Low-contrast text"
        case .dynamicType: "Fixed sizes vs scalable"
        case .grouping: "Four swipes vs one"
        case .heading: "Headings rotor"
        case .hitTarget: "WCAG 24×24 minimum"
        case .toggleState: "Announcing on / off"
        case .decorativeImage: "Noise vs hidden"
        case .announcement: "Errors & live updates"
        case .backButton: "Escape action"
        case .reduceMotion: "Respect motion settings"
        case .gestureOnly: "Hidden swipe / long-press"
        case .captions: "Sound-only content"
        case .flashing: "Seizure risk"
        case .keyboardFocus: "Next field, right keyboard"
        case .radioGroup: "Single choice, 1 of N"
        case .disabledState: "Dimmed vs truly disabled"
        case .tabs: "Selected state, not colour"
        case .informativeImage: "Images that carry meaning"
        }
    }

    var systemImage: String {
        switch self {
        case .form: "square.and.pencil"
        case .mediaList: "play.rectangle.on.rectangle"
        case .customControl: "hand.tap"
        case .slider: "slider.horizontal.3"
        case .customSlider: "slider.horizontal.below.rectangle"
        case .link: "link"
        case .iconButton: "circle.grid.2x2"
        case .colorOnly: "circle.fill"
        case .colorContrast: "circle.lefthalf.filled"
        case .dynamicType: "textformat.size"
        case .grouping: "rectangle.3.group"
        case .heading: "text.justify.left"
        case .hitTarget: "target"
        case .toggleState: "checkmark.square"
        case .decorativeImage: "sparkles"
        case .announcement: "megaphone"
        case .backButton: "chevron.backward.circle"
        case .reduceMotion: "arrow.2.circlepath"
        case .gestureOnly: "hand.draw"
        case .captions: "captions.bubble"
        case .flashing: "bolt.fill"
        case .keyboardFocus: "keyboard"
        case .radioGroup: "record.circle"
        case .disabledState: "nosign"
        case .tabs: "rectangle.split.3x1"
        case .informativeImage: "photo"
        }
    }

    /// The user groups most affected by this barrier — shown as chips so the
    /// audience sees that VoiceOver is rarely the only concern.
    var affects: [Audience] {
        switch self {
        case .form: [.screenReader, .motor, .lowVision, .cognitive]
        case .mediaList: [.screenReader, .cognitive, .switchControl]
        case .customControl: [.screenReader, .switchControl, .keyboard]
        case .slider: [.screenReader, .switchControl, .motor]
        case .customSlider: [.screenReader, .switchControl, .motor]
        case .link: [.screenReader, .switchControl, .keyboard, .colorBlind]
        case .iconButton: [.screenReader, .cognitive]
        case .colorOnly: [.colorBlind, .lowVision, .cognitive, .screenReader]
        case .colorContrast: [.lowVision, .colorBlind, .cognitive]
        case .dynamicType: [.lowVision, .cognitive]
        case .grouping: [.screenReader, .switchControl, .cognitive]
        case .heading: [.screenReader, .cognitive]
        case .hitTarget: [.motor, .lowVision, .switchControl]
        case .toggleState: [.screenReader, .switchControl]
        case .decorativeImage: [.screenReader, .cognitive]
        case .announcement: [.screenReader, .lowVision, .cognitive]
        case .backButton: [.screenReader, .switchControl, .motor]
        case .reduceMotion: [.vestibular, .cognitive]
        case .gestureOnly: [.motor, .switchControl, .screenReader, .cognitive]
        case .captions: [.deafHoH, .cognitive]
        case .flashing: [.photosensitive, .vestibular]
        case .keyboardFocus: [.keyboard, .switchControl, .motor, .cognitive]
        case .radioGroup: [.screenReader, .switchControl, .motor, .cognitive]
        case .disabledState: [.screenReader, .switchControl, .cognitive]
        case .tabs: [.screenReader, .switchControl, .colorBlind, .cognitive]
        case .informativeImage: [.screenReader, .cognitive]
        }
    }

    var explanation: Explanation {
        switch self {
        case .form:
            Explanation(
                problems: [
                    "Placeholder-only fields lose their name once the user types — a problem for screen-reader users and for anyone with memory or attention difficulties who forgets what a field was for.",
                    "The tiny image checkbox is a small, imprecise target that's hard for users with motor or dexterity issues, and it exposes no label or checked-state to assistive tech.",
                    "The icon-only submit gives no text cue about what it does."
                ],
                fixes: [
                    "Persistent, visible labels help everyone; `.textContentType` enables autofill, which especially helps motor- and cognitively-impaired users.",
                    "A `Toggle` gives a large, forgiving target and announces its on/off state.",
                    "A clearly-labelled Submit, disabled until the form is valid, makes state obvious to all users."
                ],
                code: """
                Form {
                    TextField("Email", text: $email)
                        .textContentType(.emailAddress)
                        .accessibilityLabel("Email address")

                    Toggle("I accept the terms", isOn: $accepted)

                    Button("Submit", action: submit)
                        .disabled(!accepted)
                }
                """
            )

        case .mediaList:
            Explanation(
                problems: [
                    "A wall of identical, unlabelled thumbnails is impossible to tell apart for screen-reader users, and the lack of any text label is confusing for users who rely on clear, predictable cues.",
                    "`onTapGesture` provides no button affordance, so Switch Control and Full Keyboard Access can't reliably reach the items."
                ],
                fixes: [
                    "Each item is a `Button` with a unique `.accessibilityLabel` (title + duration), so they're distinct for everyone.",
                    "A `.accessibilityHint(\"Plays the video\")` explains the outcome, and real buttons are reachable by Switch Control and the keyboard."
                ],
                code: """
                Button {
                    play(clip)
                } label: {
                    Image(systemName: "play.rectangle.fill")
                }
                .accessibilityLabel(clip.title)
                .accessibilityHint("Plays the video")
                """
            )

        case .customControl:
            Explanation(
                problems: [
                    "Tappable `Text` looks interactive but isn't a real control: it's invisible to screen readers and can't be focused by Switch Control or a hardware keyboard.",
                    "Its on/off state isn't exposed as a value."
                ],
                fixes: [
                    "A real `Button` is reachable by every input method — touch, VoiceOver, Switch Control, keyboard — and exposes its role and state.",
                    "If you must keep a fully custom control, add `.accessibilityAddTraits(.isButton)`, `.accessibilityAction`, and `.accessibilityValue`."
                ],
                code: """
                Button(action: toggleFilter) {
                    Text(isOn ? "On" : "Off")
                }
                .accessibilityLabel("Filter")
                .accessibilityValue(isOn ? "On" : "Off")

                // Fully custom alternative:
                // .accessibilityAddTraits(.isButton)
                // .accessibilityAction { toggleFilter() }
                """
            )

        case .slider:
            Explanation(
                problems: [
                    "A custom drag-only slider can only be operated by a precise drag — hard or impossible for users with motor impairments, Switch Control, or VoiceOver.",
                    "It exposes no value, so its current setting is unknowable to assistive technology."
                ],
                fixes: [
                    "A native `Slider` is operable by drag, VoiceOver swipes, Switch Control, and keyboard, and reports its value automatically.",
                    "Add a friendly `.accessibilityValue` (e.g. “40 percent”).",
                    "For a custom control, implement `.accessibilityAdjustableAction` so it isn't drag-only."
                ],
                code: """
                Slider(value: $volume, in: 0...100, step: 1)
                    .accessibilityLabel("Volume")
                    .accessibilityValue("\\(Int(volume)) percent")

                // Custom control:
                .accessibilityAdjustableAction { direction in
                    switch direction {
                    case .increment: volume += 5
                    case .decrement: volume -= 5
                    @unknown default: break
                    }
                }
                """
            )

        case .customSlider:
            Explanation(
                problems: [
                    "A custom-drawn slider operated only by a `DragGesture` exposes nothing to assistive technology: VoiceOver sees a few decorative shapes, can't read the current value, and a precise drag is the only way to change it — impossible for VoiceOver and Switch Control, and hard for many motor-impaired users.",
                    "Because it isn't a single accessibility element, there's no label, no value, and no adjustable trait to operate."
                ],
                fixes: [
                    "Keep your custom visuals, but make the control one element with `.accessibilityElement(children: .ignore)` and give it an `.accessibilityLabel` plus a spoken `.accessibilityValue`.",
                    "Add `.accessibilityAdjustableAction` so VoiceOver swipe up/down and Switch Control can change the value without a drag — the iOS analogue of Android's `progressSemantics` + `setProgress`.",
                    "Prefer a native `Slider` when you can; reach for this pattern only when the design genuinely needs a custom control."
                ],
                code: """
                CustomSliderTrack(value: $brightness)        // your own drawing
                    .accessibilityElement(children: .ignore)
                    .accessibilityLabel("Brightness")
                    .accessibilityValue("\\(Int(brightness)) percent")
                    .accessibilityAdjustableAction { direction in
                        switch direction {
                        case .increment: brightness = min(100, brightness + 5)
                        case .decrement: brightness = max(0, brightness - 5)
                        @unknown default: break
                        }
                    }
                """
            )

        case .link:
            Explanation(
                problems: [
                    "“Links” that are really one big text blob can't be focused individually by screen readers, Switch Control, or the keyboard.",
                    "Signalling a link with colour alone fails colour-blind users — there's no underline or other visible affordance.",
                    "A single tap gesture on the whole paragraph can't tell which link was meant."
                ],
                fixes: [
                    "Markdown links inside `Text` (and `Link`) are real, focusable elements reachable by every assistive technology and listed in the Links rotor.",
                    "Use clear link styling (not colour alone) so the affordance is visible to colour-blind users."
                ],
                code: """
                // Markdown — links become real accessibility elements:
                Text("Read our [privacy policy](https://example.com).")

                // Or an explicit Link:
                Link("Privacy policy",
                     destination: URL(string: "https://example.com")!)
                """
            )

        case .iconButton:
            Explanation(
                problems: [
                    "Unlabelled icons read as just “button” to screen readers.",
                    "Ambiguous icons are also a guessing game for users with cognitive load — is that a share, an upload, or an export?"
                ],
                fixes: [
                    "Give every icon button a label. `Button(\"Share\", systemImage:)` keeps the title for accessibility…",
                    "…and `.labelStyle(.iconOnly)` keeps it visually icon-only. Showing icon + text where space allows helps everyone."
                ],
                code: """
                Button("Share", systemImage: "square.and.arrow.up", action: share)
                    .labelStyle(.iconOnly)   // looks icon-only, still labelled

                // Bare image alternative:
                Button(action: delete) { Image(systemName: "trash") }
                    .accessibilityLabel("Delete")
                """
            )

        case .colorOnly:
            Explanation(
                problems: [
                    "Status is encoded only in the colour of a dot. Around 1 in 12 men and 1 in 200 women have some colour-vision deficiency, so red vs green can look identical to them.",
                    "Low-vision users, and anyone in bright sunlight or with a dimmed screen, may not distinguish the hues either.",
                    "Screen-reader users get nothing at all, since colour isn't spoken."
                ],
                fixes: [
                    "Never use colour as the only channel (WCAG 1.4.1, Use of Colour). Add text and a distinct icon shape so the meaning survives in greyscale.",
                    "The accessible version pairs each status with both a word and a different SF Symbol shape (checkmark / triangle / x).",
                    "Test with Settings ▸ Accessibility ▸ Display & Text Size ▸ Colour Filters, or Xcode's colour-blindness preview."
                ],
                code: """
                Label {
                    Text("\\(name): \\(status.text)")   // status in words
                } icon: {
                    Image(systemName: status.symbol)    // distinct SHAPE
                        .foregroundStyle(status.color)  // colour is a bonus
                }
                """
            )

        case .colorContrast:
            Explanation(
                problems: [
                    "Light-grey text on white can fall below WCAG 1.4.3's 4.5:1 ratio (3:1 for large text), making it hard to read for low-vision users, many colour-blind users, ageing eyes, and anyone in sunlight.",
                    "Low contrast increases reading effort for absolutely everyone."
                ],
                fixes: [
                    "Meet the contrast minimums (4.5:1 for body text, 3:1 for large text). System label styles adapt to light/dark automatically.",
                    "Respond to Settings ▸ Accessibility ▸ Display & Text Size ▸ Increase Contrast via `colorSchemeContrast`.",
                    "Verify ratios with a contrast checker or Xcode's Accessibility Inspector."
                ],
                code: """
                // Prefer adaptive system styles over hard-coded greys:
                Text("Checkout").foregroundStyle(.primary)
                Text("Subtitle").foregroundStyle(.secondary)

                // Respond to the user's contrast setting:
                @Environment(\\.colorSchemeContrast) private var contrast
                let stroke = contrast == .increased ? Color.black : Color.gray
                """
            )

        case .dynamicType:
            Explanation(
                problems: [
                    "Hard-coded point sizes ignore the user's preferred text size — a direct barrier for low-vision users who enlarge text.",
                    "Fixed-height rows with `.clipped()` chop text off at large accessibility sizes, also hurting users who rely on bigger text to read comfortably."
                ],
                fixes: [
                    "Use semantic fonts (`.body`, `.headline`, `.caption`) — they scale with Dynamic Type.",
                    "Let rows size themselves to their content instead of fixing a height.",
                    "Scale custom dimensions (icons, padding) with `@ScaledMetric`."
                ],
                code: """
                Text("Headline").font(.headline)   // scales automatically

                @ScaledMetric private var iconSize: CGFloat = 28
                Image(systemName: "newspaper")
                    .frame(width: iconSize, height: iconSize)

                // Tip: raise the text size in Control Center to compare.
                """
            )

        case .grouping:
            Explanation(
                problems: [
                    "A card read as avatar + name + role + chevron is four separate stops — slow and confusing for screen-reader and Switch-Control users who must step through each piece.",
                    "Four elements also mean four landing points for switch and keyboard users when one would do."
                ],
                fixes: [
                    "Combine the children into one element so the card reads as a single item with one label.",
                    "Make the whole card a `Button` so it has one clear action.",
                    "Hide the decorative chevron, or fold it into the combined label."
                ],
                code: """
                Button(action: openProfile) {
                    HStack { avatar; nameAndRole; chevron }
                }
                .accessibilityElement(children: .combine)
                .accessibilityLabel("Jane Appleseed, Product Designer")
                .accessibilityHint("Opens profile")
                """
            )

        case .heading:
            Explanation(
                problems: [
                    "Without header traits, screen-reader users lose the Headings rotor and must swipe through everything to find a section.",
                    "The screen also has no programmatic structure, which hurts orientation for users who navigate by region."
                ],
                fixes: [
                    "Mark each title with `.accessibilityAddTraits(.isHeader)` so it appears in the rotor and conveys structure.",
                    "Use real section structure (e.g. `Section`) where possible — it adds heading semantics for you."
                ],
                code: """
                Text("Getting started")
                    .font(.title2).bold()
                    .accessibilityAddTraits(.isHeader)
                """
            )

        case .hitTarget:
            Explanation(
                problems: [
                    "A target below WCAG 2.2's 24×24 minimum (SC 2.5.8) is hard to hit for users with tremor, limited dexterity, or large fingers — and for anyone using the phone one-handed or on the move.",
                    "It's also a tiny landing zone for Switch Control and harder to see for low-vision users."
                ],
                fixes: [
                    "Give interactive elements at least 24×24 of hittable area (WCAG 2.5.8); Apple's HIG suggests an even more generous 44×44 pt.",
                    "Expand the area with `.frame(minWidth: 24, minHeight: 24)` and `.contentShape(.rect)` without changing the icon's visual size.",
                    "Use `Button` so the whole area is the target."
                ],
                code: """
                Button(action: close) {
                    Image(systemName: "xmark")
                }
                .frame(minWidth: 24, minHeight: 24)  // WCAG 2.5.8 minimum
                .contentShape(.rect)
                .accessibilityLabel("Close")
                """
            )

        case .toggleState:
            Explanation(
                problems: [
                    "A custom checkbox that only swaps its image never announces on/off to screen readers.",
                    "It also lacks the toggle trait, so it isn't reliably reachable or operable by Switch Control."
                ],
                fixes: [
                    "Prefer `Toggle`, which announces its label and “on” / “off” to every assistive technology.",
                    "For a custom control, add `.accessibilityAddTraits(.isToggle)` and `.accessibilityValue`."
                ],
                code: """
                Toggle("Remember me", isOn: $remember)   // announces on / off

                // Custom checkbox:
                Button(action: toggle) { checkboxLabel }
                    .accessibilityAddTraits(.isToggle)
                    .accessibilityValue(isOn ? "On" : "Off")
                """
            )

        case .decorativeImage:
            Explanation(
                problems: [
                    "Announcing every decorative flourish wastes screen-reader users' time.",
                    "It also adds cognitive noise for users who are easily overwhelmed — the real content is buried under “sparkles, sparkles, image”."
                ],
                fixes: [
                    "Hide decorative images with `.accessibilityHidden(true)` or `Image(decorative:)`.",
                    "Keep only meaningful content in the accessibility tree, and combine decorated labels so they read as one clean phrase."
                ],
                code: """
                Image(systemName: "sparkles")
                    .accessibilityHidden(true)     // pure decoration

                Image(decorative: "headerBackground") // never announced
                """
            )

        case .announcement:
            Explanation(
                problems: [
                    "A silent, visual-only error leaves screen-reader users unaware that anything happened.",
                    "A low-vision user zoomed into a different part of the screen can miss it too.",
                    "A plain announcement at default priority is easily dropped when the view updates at the same moment."
                ],
                fixes: [
                    "Post a SwiftUI announcement when the error appears, so VoiceOver speaks it without the user going looking.",
                    "Build it from an `AttributedString` and set `.accessibilitySpeechAnnouncementPriority = .high` so it isn't dropped or interrupted by the surrounding UI update.",
                    "The same pattern covers any async/live update (loading finished, item added)."
                ],
                code: """
                Button("Submit") {
                    guard email.isEmpty else { error = nil; return }
                    error = "Email is required"

                    var announcement = AttributedString("Email is required")
                    announcement.accessibilitySpeechAnnouncementPriority = .high
                    AccessibilityNotification.Announcement(announcement).post()
                }

                Text(error)   // shown visually; the announcement speaks it
                """
            )

        case .backButton:
            Explanation(
                problems: [
                    "The custom back chevron is an icon-only `Button` — screen readers announce just “button” with no label.",
                    "It has no escape action, so the VoiceOver two-finger “scrub” gesture and Switch Control's back do nothing. Assistive-tech and motor-impaired users have no quick way out.",
                    "Hiding the system back button removes that free behaviour without replacing it."
                ],
                fixes: [
                    "Give the back control a real label like “Back”.",
                    "Add `.accessibilityAction(.escape)` so the scrub gesture (and Switch Control's back) dismisses the screen.",
                    "Best of all: keep the built-in navigation bar back button, which already does all of this."
                ],
                code: """
                struct DetailView: View {
                    @Environment(\\.dismiss) private var dismiss

                    var body: some View {
                        content
                            .navigationBarBackButtonHidden()
                            .toolbar {
                                ToolbarItem(placement: .topBarLeading) {
                                    Button("Back", systemImage: "chevron.backward") {
                                        dismiss()
                                    }
                                }
                            }
                            // Two-finger scrub / Switch-Control back dismisses too:
                            .accessibilityAction(.escape) { dismiss() }
                    }
                }
                """
            )

        case .reduceMotion:
            Explanation(
                problems: [
                    "Large parallax, zoom, or spinning animations can trigger nausea, dizziness, or migraines for users with vestibular disorders.",
                    "Constant motion is also distracting for users with attention difficulties."
                ],
                fixes: [
                    "Honour `@Environment(\\.accessibilityReduceMotion)`: swap big motion for a quick cross-fade, or no animation at all.",
                    "Keep any essential animation small and brief."
                ],
                code: """
                @Environment(\\.accessibilityReduceMotion) private var reduceMotion

                withAnimation(reduceMotion ? nil : .spring) {
                    expanded.toggle()
                }
                // Or choose a cross-fade instead of movement when reduced.
                """
            )

        case .gestureOnly:
            Explanation(
                problems: [
                    "Hiding an action behind a swipe or long-press with no visible button is undiscoverable for many users, and unusable for those who can't perform the gesture (motor impairments, Switch Control).",
                    "Screen-reader users may never learn the action exists — there's no cue."
                ],
                fixes: [
                    "Always offer a visible, standard control as well as (or instead of) the gesture.",
                    "If you use list swipe actions, add them via `swipeActions` — they're also surfaced in VoiceOver's Actions rotor — and still provide a button for non-gesture users."
                ],
                code: """
                // Visible control everyone can use:
                Button("Delete", systemImage: "trash", role: .destructive) {
                    delete(item)
                }

                // swipeActions are also exposed to VoiceOver's Actions rotor:
                .swipeActions {
                    Button("Delete", role: .destructive) { delete(item) }
                }
                """
            )

        case .captions:
            Explanation(
                problems: [
                    "Video or audio that carries information only in sound excludes Deaf and hard-of-hearing users.",
                    "It also fails anyone in a loud place, a quiet place without headphones, or someone learning the language."
                ],
                fixes: [
                    "Provide captions/subtitles for speech and important sounds, plus a transcript where possible.",
                    "Expose a visible captions control and respect the system's closed-caption setting.",
                    "`VideoPlayer` (AVKit) surfaces the system caption controls automatically."
                ],
                code: """
                import AVKit
                VideoPlayer(player: player)   // shows system caption controls

                // Respect the user's "always show captions" preference:
                import MediaAccessibility
                let alwaysOn =
                    MACaptionAppearanceGetDisplayType(.user) == .alwaysOn
                """
            )

        case .flashing:
            Explanation(
                problems: [
                    "Content that flashes more than three times per second can trigger seizures in people with photosensitive epilepsy (WCAG 2.3.1).",
                    "Rapid flashing is also disorienting for vestibular and migraine-prone users."
                ],
                fixes: [
                    "Never flash faster than three times per second — especially for large or high-contrast areas.",
                    "Convey status with a steady icon + text, or a single slow, gentle pulse.",
                    "(This demo is deliberately kept small and under ~2 Hz so it isn't itself a hazard.)"
                ],
                code: """
                // Avoid rapid flashing entirely — show state steadily:
                Label("Recording", systemImage: "record.circle.fill")
                    .foregroundStyle(.red)
                """
            )

        case .keyboardFocus:
            Explanation(
                problems: [
                    "With no focus wiring, there's no way to move from one field to the next without reaching up to tap each one — slow for everyone and a real barrier for users on a hardware keyboard or Switch Control.",
                    "A default, autocapitalised keyboard for an email address (no “@” key, no autofill) adds friction, especially for motor- and cognitively-impaired users."
                ],
                fixes: [
                    "Drive focus with `@FocusState` and move it in `.onSubmit`, so Return jumps to the next field and finally submits.",
                    "Set `.submitLabel(.next)` / `.submitLabel(.done)` so the keyboard's action key matches what will happen.",
                    "Choose the right `.keyboardType` and `.textContentType` so the correct keys and autofill are offered."
                ],
                code: """
                @FocusState private var focus: Field?

                TextField("Email", text: $email)
                    .focused($focus, equals: .email)
                    .submitLabel(.next)
                SecureField("Password", text: $password)
                    .focused($focus, equals: .password)
                    .submitLabel(.done)
                // Return moves to the next field, then submits:
                .onSubmit { focus = (focus == .email) ? .password : nil }
                """
            )

        case .radioGroup:
            Explanation(
                problems: [
                    "A column of tappable circles isn't a real selection control: VoiceOver doesn't know they're radio buttons, can't say which is selected, and gives no “1 of 3” position.",
                    "Switch Control and the keyboard can't step through the options as a single related group."
                ],
                fixes: [
                    "A `Picker` is a real single-choice control: it exposes each option's selected state and the group relationship for free.",
                    "`.pickerStyle(.inline)` keeps the options visible; `.segmented` is the tab-like variant. (The `.radioGroup` style is macOS-only.)",
                    "For a fully custom control, add `.accessibilityAddTraits(.isSelected)` to the chosen row and group the options."
                ],
                code: """
                Picker("Shipping method", selection: $method) {
                    ForEach(ShippingMethod.allCases) { method in
                        Text(method.label).tag(method)
                    }
                }
                .pickerStyle(.inline)   // each row: "selected, 1 of 3"
                """
            )

        case .disabledState:
            Explanation(
                problems: [
                    "A control greyed out with `.opacity` only *looks* disabled: it's still focusable and tappable, so VoiceOver and Switch Control users can select it, try to activate it, and get nothing — with no hint that it's unavailable.",
                    "Nothing announces *why* it's unavailable, leaving the user to guess what to do."
                ],
                fixes: [
                    "Use `.disabled(true)` so the system marks the control unavailable: VoiceOver appends “dimmed” and skips it as an action.",
                    "Spell out the condition in nearby text (or a value / hint) so users know how to enable it."
                ],
                code: """
                Button("Submit", action: submit)
                    .disabled(!isFormValid)   // VoiceOver says "dimmed"

                if !isFormValid {
                    Text("Accept the terms to continue.")
                        .font(.footnote)
                }
                """
            )

        case .tabs:
            Explanation(
                problems: [
                    "A custom “tab bar” of coloured text labels signals the active tab with colour only — colour-blind and low-vision users can't tell which is selected.",
                    "VoiceOver reads the labels as plain text with no tab role, no selected state, and no “2 of 3” position, so screen-reader and Switch-Control users lose their place."
                ],
                fixes: [
                    "A native `TabView` exposes the tab role and selected state automatically.",
                    "For a custom segmented control, add `.accessibilityAddTraits(.isSelected)` to the active segment — a `Picker(.segmented)` gets this for free."
                ],
                code: """
                // Custom segmented control done right:
                ForEach(Pane.allCases) { pane in
                    Button(pane.title) { selected = pane }
                        .accessibilityAddTraits(selected == pane ? [.isSelected] : [])
                }

                // Or simply: Picker(...).pickerStyle(.segmented)
                """
            )

        case .informativeImage:
            Explanation(
                problems: [
                    "Images that carry information — a chart, a product photo, a status icon — with no description are announced as a bare “image”, so VoiceOver users miss content everyone else can see.",
                    "A generic label like “image” tells the user nothing about what the picture actually shows."
                ],
                fixes: [
                    "Give informative images a meaningful `.accessibilityLabel` that conveys what they show (e.g. “Beach at sunset”).",
                    "Reserve hiding (`.accessibilityHidden(true)` or `Image(decorative:)`) for *decorative* images — see the Decorative images example for the other half of this rule."
                ],
                code: """
                Image("beachSunset")
                    .accessibilityLabel("Beach at sunset")   // describe the content

                // Decorative images get the opposite treatment:
                Image("flourish").accessibilityHidden(true)
                """
            )
        }
    }
}
