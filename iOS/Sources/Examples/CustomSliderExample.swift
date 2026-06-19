import SwiftUI

/// A hand-drawn slider (track + fill + thumb) operated by a drag gesture.
///
/// Both demos below use this *exact same* control — the only difference is the
/// accessibility layer wrapped around it in the accessible version. That's the
/// whole point: you rarely need to change a custom control's visuals to make it
/// accessible, you need to describe it to assistive technology.
private struct CustomSliderTrack: View {
    @Binding var value: Double
    private let trackWidth: CGFloat = 280

    var body: some View {
        ZStack(alignment: .leading) {
            Capsule()
                .fill(.gray.opacity(0.3))
                .frame(width: trackWidth, height: 8)
            Capsule()
                .fill(.blue)
                .frame(width: trackWidth * value / 100, height: 8)
            Circle()
                .fill(.white)
                .frame(width: 28, height: 28)
                .shadow(radius: 2)
                .offset(x: trackWidth * value / 100 - 14)
        }
        .frame(width: trackWidth, height: 28)
        .contentShape(.rect)
        .gesture(
            DragGesture(minimumDistance: 0)
                .onChanged { gesture in
                    let x = min(max(0, gesture.location.x), trackWidth)
                    value = Double(x / trackWidth) * 100
                }
        )
    }
}

// MARK: - Accessible

/// The same custom-drawn slider, made fully operable by assistive technology:
/// one adjustable element with a label, a spoken value, and an adjustable
/// action, so VoiceOver swipes and Switch Control can change it without a drag.
struct CustomSliderAccessible: View {
    @State private var brightness: Double = 50

    var body: some View {
        VStack(alignment: .leading, spacing: 24) {
            Text("Brightness: \(brightness, format: .number.precision(.fractionLength(0)))")
                .font(.headline)

            CustomSliderTrack(value: $brightness)
                // Treat the whole control as one element and supply the
                // semantics a native Slider would give for free.
                .accessibilityElement(children: .ignore)
                .accessibilityLabel("Brightness")
                .accessibilityValue("\(Int(brightness)) percent")
                // The key fix: VoiceOver swipe up/down and Switch Control now
                // adjust the value — no precise drag required. This is the iOS
                // analogue of Android's progressSemantics + setProgress.
                .accessibilityAdjustableAction { direction in
                    switch direction {
                    case .increment: brightness = min(100, brightness + 5)
                    case .decrement: brightness = max(0, brightness - 5)
                    @unknown default: break
                    }
                }

            Text("Turn on VoiceOver, focus the slider, and swipe up or down — no drag needed.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// The identical control with no accessibility layer: VoiceOver sees only a few
/// decorative shapes, can't read the value, and the one way to change it is a
/// precise drag — unusable with VoiceOver or Switch Control.
struct CustomSliderInaccessible: View {
    @State private var brightness: Double = 50

    var body: some View {
        VStack(alignment: .leading, spacing: 24) {
            Text("Brightness: \(brightness, format: .number.precision(.fractionLength(0)))")
                .font(.headline)

            // ⚠️ A drag-only custom control with no element, label, value, or
            //    adjustable action. There's nothing for VoiceOver to focus or
            //    operate, and a drag is the only input it accepts.
            CustomSliderTrack(value: $brightness)

            Text("Try this with VoiceOver on: there's nothing to read or adjust.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}
