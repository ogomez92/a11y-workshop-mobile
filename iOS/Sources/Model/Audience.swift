import Foundation

/// A group of users a particular accessibility barrier affects.
///
/// Shown as chips on the explanation screen to make the point that VoiceOver is
/// rarely the only thing at stake.
enum Audience: String, CaseIterable, Identifiable, Hashable {
    case screenReader
    case lowVision
    case colorBlind
    case motor
    case switchControl
    case cognitive
    case deafHoH
    case vestibular
    case photosensitive
    case keyboard

    var id: String { rawValue }

    var label: String {
        switch self {
        case .screenReader: "VoiceOver"
        case .lowVision: "Low vision"
        case .colorBlind: "Colour blind"
        case .motor: "Motor / dexterity"
        case .switchControl: "Switch Control"
        case .cognitive: "Cognitive"
        case .deafHoH: "Deaf / hard of hearing"
        case .vestibular: "Vestibular"
        case .photosensitive: "Photosensitive"
        case .keyboard: "Keyboard"
        }
    }

    var systemImage: String {
        switch self {
        case .screenReader: "eye.slash"
        case .lowVision: "eyeglasses"
        case .colorBlind: "paintpalette"
        case .motor: "hand.raised"
        case .switchControl: "switch.2"
        case .cognitive: "brain"
        case .deafHoH: "ear"
        case .vestibular: "figure.walk.motion"
        case .photosensitive: "bolt.fill"
        case .keyboard: "keyboard"
        }
    }
}
