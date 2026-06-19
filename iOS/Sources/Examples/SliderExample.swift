import SwiftUI

// MARK: - Accessible

/// A native `Slider`, which is adjustable and reports its value, plus a
/// friendly spoken value.
struct SliderAccessible: View {
    @State private var volume: Double = 50

    var body: some View {
        VStack(alignment: .leading, spacing: 24) {
            Text("Volume: \(volume, format: .number.precision(.fractionLength(0)))")
                .font(.headline)

            Slider(value: $volume, in: 0...100, step: 1)
                .accessibilityLabel("Volume")
                .accessibilityValue("\(Int(volume)) percent")

            Text("Swipe up or down with VoiceOver to adjust.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// A hand-built slider with a drag gesture that exposes nothing to VoiceOver:
/// no value, no adjustable action.
struct SliderInaccessible: View {
    @State private var value: Double = 50
    private let trackWidth: CGFloat = 280

    var body: some View {
        VStack(alignment: .leading, spacing: 24) {
            Text("Volume: \(value, format: .number.precision(.fractionLength(0)))")
                .font(.headline)

            // ⚠️ Custom track + drag. There's no accessibilityValue and no
            //    adjustableAction, so VoiceOver users can neither read nor
            //    change the value.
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
        .padding()
    }
}
