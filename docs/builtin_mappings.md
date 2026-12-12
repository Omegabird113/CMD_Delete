# Builtin Mappings

This page includes the entire JSON contents and sharecodes of every builtin mappings set.

## builtin:emacs_mac

JSON:

```json
{
	"fv": 5,
	"strict": true,
	"meta": {
		"name": "Emacs (Mac)",
		"author": "$$cmd_delete$$",
		"description": "Pre-bundled Emacs-style mappings for macOS. Note that these may not perfectly mirror Emacs's behavior.",
		"version": "$$cmd_delete$$",
		"license": "Apache-2.0 OR CC-BY-4.0",
		"credits": "The original program(s) and any contributors to CMD + Delete.",
		"id": "emacs_mac",
		"systems": [
			"mac"
		]
	},
	"actions": {
		"NAV_LINE_LEFT": [
			{
				"key": "a",
				"control": true,
				"shift": false
			}
		],
		"NAV_LINE_RIGHT": [
			{
				"key": "e",
				"control": true,
				"shift": false
			}
		],
		"NAV_WORD_LEFT": [
			{
				"key": "b",
				"altOption": true,
				"shift": false
			}
		],
		"NAV_WORD_RIGHT": [
			{
				"key": "f",
				"altOption": true,
				"shift": false
			}
		],
		"SEL_LINE_LEFT": [
			{
				"key": "a",
				"control": true,
				"shift": true
			}
		],
		"SEL_LINE_RIGHT": [
			{
				"key": "e",
				"control": true,
				"shift": true
			}
		],
		"SEL_WORD_LEFT": [
			{
				"key": "b",
				"altOption": true,
				"shift": true
			}
		],
		"SEL_WORD_RIGHT": [
			{
				"key": "f",
				"altOption": true,
				"shift": true
			}
		],
		"DEL_LINE_LEFT": [
			{
				"key": "u",
				"control": true
			}
		],
		"DEL_LINE_RIGHT": [
			{
				"key": "k",
				"control": true
			}
		],
		"DEL_WORD_LEFT": [
			{
				"key": "backspace",
				"altOption": true
			}
		],
		"DEL_WORD_RIGHT": [
			{
				"key": "d",
				"altOption": true
			}
		],
		"NAV_TEXT_START": [
			{
				"key": "comma",
				"altOption": true,
				"shift": false
			}
		],
		"NAV_TEXT_END": [
			{
				"key": "period",
				"altOption": true,
				"shift": false
			}
		],
		"SEL_TEXT_START": [
			{
				"key": "comma",
				"altOption": true,
				"shift": true
			}
		],
		"SEL_TEXT_END": [
			{
				"key": "period",
				"altOption": true,
				"shift": true
			}
		],
		"SEL_TEXT_UP": [
			{
				"key": "p",
				"control": true,
				"shift": true
			}
		],
		"SEL_TEXT_DOWN": [
			{
				"key": "n",
				"control": true,
				"shift": true
			}
		],
		"OVR_NAV_CHAR_LEFT": [
			{
				"key": "b",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "left",
				"shift": false
			}
		],
		"OVR_NAV_CHAR_RIGHT": [
			{
				"key": "f",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "right",
				"shift": false
			}
		],
		"OVR_SEL_CHAR_LEFT": [
			{
				"key": "b",
				"control": true,
				"shift": true,
				"altOption": false
			},
			{
				"key": "left",
				"shift": true
			}
		],
		"OVR_SEL_CHAR_RIGHT": [
			{
				"key": "f",
				"control": true,
				"shift": true,
				"altOption": false
			},
			{
				"key": "right",
				"shift": true
			}
		],
		"OVR_DEL_CHAR_LEFT": [
			{
				"key": "h",
				"control": true,
				"altOption": false
			},
			{
				"key": "backspace",
				"altOption": false,
				"shift": false
			}
		],
		"OVR_DEL_CHAR_RIGHT": [
			{
				"key": "d",
				"control": true,
				"altOption": false
			},
			{
				"key": "delete"
			}
		],
		"OVR_NAV_TEXT_UP": [
			{
				"key": "p",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "up",
				"shift": false
			}
		],
		"OVR_NAV_TEXT_DOWN": [
			{
				"key": "n",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "down",
				"shift": false
			}
		],
		"OVR_COPY": [
			{
				"key": "w",
				"altOption": true,
				"control": false
			}
		],
		"OVR_CUT": [
			{
				"key": "w",
				"control": true,
				"altOption": false
			}
		],
		"OVR_PASTE": [
			{
				"key": "y",
				"control": true,
				"altOption": false
			}
		],
		"OVR_SELECT_ALL": [
			{
				"key": "a",
				"superCommand": true,
				"altOption": false,
				"control": false
			}
		]
	},
	"flags": {
		"overrideVanillaNavigation": true,
		"crossLineSignMovement": true,
		"nativeStyleWordBoundaries": true
	}
}
```

Sharecode:
`CDS:EV2:H4sIAAAAAAAA_51WYW-bMBD9KxbKh1ZLoqjaNCnfUmBrpTRECW1XbVXkwBGsgo1skwpV_e89J2lHCDSkH0CyuXfv3vPZ-MWK1tbwR9dSWrJAW0Mtc-haKWhqDV8sTlOwhpab0kCRsxsanFtdi-Y6FhKnO50gDRchJKCh08EvIahAskwzwfHzVEJvmfMwgZBsMvSULhIgKc0yxleKRELiIPDmfTIRGoiOqcYXKBNTEC40yUBGEOikICmTEuM3if7lg8HFT0WWENM1E7KP3GuQast7UFbCAuDKCBllNIihd9EfEG9GbLt3-dD73h9gTCAhZFphjB8DEZKtGKcJyaRYSZqeqXNCeYhPQQLB0atlroVURAti3zjkG3E2dKYQFmISMGUu8IUTqlAaUkz91zITj69oYWA8UsbiyehuMb6euIux-8vHmBfrCQrMQE1Rhkok76uiYhbhEkU0UfD62P0PnV3_vipjoR323ps5VdqlWeBEe7tFPAKuEkdt0HN3fKJiM9hDthdchp6q9wB7itx3sNOgNq-WvBdcZXpqiq7VRIMnhZ0Oh-XtwaokYX28WW3f_eMv5v5oVo4PRJrStv2yyeBOnBIeNzcTNaT1LfOlEspL-JUKDvC30zK8VdttcI53Pykh-VGkdzdbGN_sq9Gsrmk_2d97crYedt-hCWDYocF7bHVt_kU6PEfjJj7jzWnqtoO24spOfnC113aMrCKtzOY0KIsPyZrzN-zineV1hjpNIsNTeLc_TqvcFad0_tGWyLNP-u-0vXKUKxTPvIHN9qYPJZLnukPgg3UfeetXgMe83QGno7nvlqBFeyj2r2v7i9F4XPlhqhzPMNucgjxsSnIoBK8gUUJXmwuIwJuTZCHcUc6ShE7wRrWiey5IodSYcZizFb_B8BT4x_7gGLqGubnY3QsZXgq88FHJQO12xOsbq7yTEmIKAAA:DF2692DBE6B3E39BE5E648DBCC2438CCC142C61E63599EFB8D9FB38B`

## builtin:emacs_windows_linux

JSON:

```json
{
	"fv": 5,
	"strict": true,
	"meta": {
		"name": "Emacs (Windows/Linux)",
		"author": "$$cmd_delete$$",
		"description": "Pre-bundled Emacs-style mappings for Windows and Linux. Note that these may not perfectly mirror Emacs's behavior.",
		"version": "$$cmd_delete$$",
		"license": "Apache-2.0 OR CC-BY-4.0",
		"credits": "The original program(s) and any contributors to CMD + Delete.",
		"id": "emacs_windows_linux",
		"systems": [
			"windows",
			"linux"
		]
	},
	"actions": {
		"NAV_LINE_LEFT": [
			{
				"key": "a",
				"control": true,
				"shift": false
			}
		],
		"NAV_LINE_RIGHT": [
			{
				"key": "e",
				"control": true,
				"shift": false
			}
		],
		"NAV_WORD_LEFT": [
			{
				"key": "b",
				"altOption": true,
				"shift": false
			}
		],
		"NAV_WORD_RIGHT": [
			{
				"key": "f",
				"altOption": true,
				"shift": false
			}
		],
		"SEL_LINE_LEFT": [
			{
				"key": "a",
				"control": true,
				"shift": true
			}
		],
		"SEL_LINE_RIGHT": [
			{
				"key": "e",
				"control": true,
				"shift": true
			}
		],
		"SEL_WORD_LEFT": [
			{
				"key": "b",
				"altOption": true,
				"shift": true
			}
		],
		"SEL_WORD_RIGHT": [
			{
				"key": "f",
				"altOption": true,
				"shift": true
			}
		],
		"DEL_LINE_LEFT": [
			{
				"key": "u",
				"control": true
			}
		],
		"DEL_LINE_RIGHT": [
			{
				"key": "k",
				"control": true
			}
		],
		"DEL_WORD_LEFT": [
			{
				"key": "backspace",
				"altOption": true
			}
		],
		"DEL_WORD_RIGHT": [
			{
				"key": "d",
				"altOption": true
			}
		],
		"NAV_TEXT_START": [
			{
				"key": "comma",
				"altOption": true,
				"shift": false
			}
		],
		"NAV_TEXT_END": [
			{
				"key": "period",
				"altOption": true,
				"shift": false
			}
		],
		"SEL_TEXT_START": [
			{
				"key": "comma",
				"altOption": true,
				"shift": true
			}
		],
		"SEL_TEXT_END": [
			{
				"key": "period",
				"altOption": true,
				"shift": true
			}
		],
		"SEL_TEXT_UP": [
			{
				"key": "p",
				"control": true,
				"shift": true
			}
		],
		"SEL_TEXT_DOWN": [
			{
				"key": "n",
				"control": true,
				"shift": true
			}
		],
		"OVR_NAV_CHAR_LEFT": [
			{
				"key": "b",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "left",
				"shift": false
			}
		],
		"OVR_NAV_CHAR_RIGHT": [
			{
				"key": "f",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "right",
				"shift": false
			}
		],
		"OVR_SEL_CHAR_LEFT": [
			{
				"key": "b",
				"control": true,
				"shift": true,
				"altOption": false
			},
			{
				"key": "left",
				"shift": true
			}
		],
		"OVR_SEL_CHAR_RIGHT": [
			{
				"key": "f",
				"control": true,
				"shift": true,
				"altOption": false
			},
			{
				"key": "right",
				"shift": true
			}
		],
		"OVR_DEL_CHAR_LEFT": [
			{
				"key": "h",
				"control": true,
				"altOption": false
			},
			{
				"key": "backspace",
				"altOption": false
			}
		],
		"OVR_DEL_CHAR_RIGHT": [
			{
				"key": "d",
				"control": true,
				"altOption": false
			},
			{
				"key": "delete"
			}
		],
		"OVR_NAV_TEXT_UP": [
			{
				"key": "p",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "up",
				"shift": false
			}
		],
		"OVR_NAV_TEXT_DOWN": [
			{
				"key": "n",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "down",
				"shift": false
			}
		],
		"OVR_COPY": [
			{
				"key": "w",
				"altOption": true,
				"control": false
			}
		],
		"OVR_CUT": [
			{
				"key": "w",
				"control": true,
				"altOption": false
			}
		],
		"OVR_PASTE": [
			{
				"key": "y",
				"control": true,
				"altOption": false
			}
		]
	},
	"flags": {
		"overrideVanillaNavigation": true,
		"crossLineSignMovement": true,
		"nativeStyleWordBoundaries": true
	}
}
```

Sharecode:
`CDS:EV2:H4sIAAAAAAAA_51W0W7aMBT9FcviodWAoWrTJN4oydZKFBCkZdVWRSa5IVYTG9kObVT132cH2iUhKUlfkJDvueec62O4LzjY4eH3LpZKUE_hoRIJdHEMiuDhC2YkBjzEdkw8ic5WlPn8SX6dUJY8n-MuJokKudAFnY4X-64PESjodPSJD9ITdKsoZ_p4LqC3TpgfgY-yXj2p0ghQTLZbyjYSBVygQ3dEmI8yhj6acgVIhUTpD5CmPkWMK7QFEYCnohTFVAiNzZr-TQaDix8SrSEkO8pFX-vYgZB7DUcSI-oBk8beaEu8EHoX_QGaLdB43Lu8733rD3SNJ8CnSuoaJwTEBd1QRiK0FXwjSHwmzzO1hKXI40xPcJ0oLiRSHI1vLPQFWRmdEUJ93QSMTPdpb9SNjEl9JFOpINYkf_DhKFNnDh9e9ZA9M0VprmM6unMn11Pbndg_HV3_gh8h1X2JkWoE8OjtBmVIA32dAYkkvD50_0MX17-u8lhohl3NFlaZdm0iEKnZ4ZpPgMvEQRP00p60dGy-FJDNDeehbf0eYdvYfQNbNW6TsuRCcZnpsa660hPxHqXOPxzLK8DKJH51vbltx_7tuEtntMjXezyOSdO8ZB3sqZXD6ydPeQVpdWQ-JSF_hZ9RcIS_nefhjWKX4azZappDspPI2d3CNXMbX40WVaH94H0X7Oxn2H2DRqDLjgdcYKuK-Sfp9K9rWMdnZtPO3f5LU3P5Sb5zNfd2iqxkLc9m1TgLj8nq-9e84sIIrTpbfhum_R8ozuegTdZPhiDZfpC4dq_jJJf-q2U1bOPZ_D5H8lT17N9Zi8hbpwQ8NdsDcD5aOnYOmjaB6v0giMgm2w64XnYE9eGOMBpFZKqXoA0pCBZcSr1awZJu2I0uj4G9h5fp0h0szV624sK_5HpfI4KCPMT19R_xsxWlKwoAAA:D180FD1F94FB7BD72EE701F83D2B2E163EE8CFA9839D18642741C003`

## builtin:mac

JSON:

```json
{
	"fv": 5,
	"strict": true,
	"meta": {
		"name": "Mac mappings",
		"author": "$$cmd_delete$$",
		"description": "Pre-bundled mappings for macOS.",
		"version": "$$cmd_delete$$",
		"license": "Apache-2.0 OR CC-BY-4.0",
		"credits": "Any contributors to CMD + Delete.",
		"id": "mac",
		"systems": [
			"mac"
		]
	},
	"actions": {
		"NAV_TEXT_START": [
			{
				"key": "up",
				"superCommand": true,
				"altOption": false,
				"shift": false
			}
		],
		"SEL_TEXT_START": [
			{
				"key": "up",
				"superCommand": true,
				"altOption": false,
				"shift": true
			}
		],
		"NAV_TEXT_END": [
			{
				"key": "down",
				"superCommand": true,
				"altOption": false,
				"shift": false
			}
		],
		"SEL_TEXT_END": [
			{
				"key": "down",
				"superCommand": true,
				"altOption": false,
				"shift": true
			}
		],
		"NAV_LINE_LEFT": [
			{
				"key": "left",
				"superCommand": true,
				"altOption": false,
				"shift": false
			}
		],
		"SEL_LINE_LEFT": [
			{
				"key": "left",
				"superCommand": true,
				"altOption": false,
				"shift": true
			}
		],
		"NAV_LINE_RIGHT": [
			{
				"key": "right",
				"superCommand": true,
				"altOption": false,
				"shift": false
			}
		],
		"SEL_LINE_RIGHT": [
			{
				"key": "right",
				"superCommand": true,
				"altOption": false,
				"shift": true
			}
		],
		"NAV_WORD_LEFT": [
			{
				"key": "left",
				"superCommand": false,
				"altOption": true,
				"shift": false
			}
		],
		"SEL_WORD_LEFT": [
			{
				"key": "left",
				"superCommand": false,
				"altOption": true,
				"shift": true
			}
		],
		"NAV_WORD_RIGHT": [
			{
				"key": "right",
				"superCommand": false,
				"altOption": true,
				"shift": false
			}
		],
		"SEL_WORD_RIGHT": [
			{
				"key": "right",
				"superCommand": false,
				"altOption": true,
				"shift": true
			}
		],
		"DEL_LINE_LEFT": [
			{
				"key": "backspace",
				"superCommand": true,
				"altOption": false
			}
		],
		"DEL_LINE_RIGHT": [
			{
				"key": "delete",
				"superCommand": true,
				"altOption": false
			}
		],
		"DEL_WORD_LEFT": [
			{
				"key": "backspace",
				"superCommand": false,
				"altOption": true
			}
		],
		"DEL_WORD_RIGHT": [
			{
				"key": "delete",
				"superCommand": false,
				"altOption": true
			}
		],
		"SEL_TEXT_UP": [
			{
				"key": "up",
				"superCommand": false,
				"altOption": false,
				"shift": true
			}
		],
		"SEL_TEXT_DOWN": [
			{
				"key": "down",
				"superCommand": false,
				"altOption": false,
				"shift": true
			}
		],
		"OVR_NAV_CHAR_LEFT": [
			{
				"key": "left",
				"superCommand": false,
				"altOption": false,
				"shift": false
			}
		],
		"OVR_NAV_CHAR_RIGHT": [
			{
				"key": "right",
				"superCommand": false,
				"altOption": false,
				"shift": false
			}
		],
		"OVR_SEL_CHAR_LEFT": [
			{
				"key": "left",
				"superCommand": false,
				"altOption": false,
				"shift": true
			}
		],
		"OVR_SEL_CHAR_RIGHT": [
			{
				"key": "right",
				"superCommand": false,
				"altOption": false,
				"shift": true
			}
		],
		"OVR_DEL_CHAR_LEFT": [
			{
				"key": "backspace",
				"superCommand": false,
				"altOption": false,
				"shift": false
			}
		],
		"OVR_DEL_CHAR_RIGHT": [
			{
				"key": "delete",
				"superCommand": false,
				"altOption": false,
				"shift": false
			}
		],
		"OVR_NAV_TEXT_UP": [
			{
				"key": "up",
				"superCommand": false,
				"altOption": false,
				"shift": false
			}
		],
		"OVR_NAV_TEXT_DOWN": [
			{
				"key": "down",
				"superCommand": false,
				"altOption": false,
				"shift": false
			}
		],
		"OVR_COPY": [
			{
				"key": "c",
				"superCommand": true
			}
		],
		"OVR_CUT": [
			{
				"key": "x",
				"superCommand": true
			}
		],
		"OVR_PASTE": [
			{
				"key": "v",
				"superCommand": true
			}
		],
		"OVR_SELECT_ALL": [
			{
				"key": "a",
				"superCommand": true
			}
		]
	},
	"flags": {
		"overrideVanillaNavigation": true,
		"crossLineSignMovement": true,
		"nativeStyleWordBoundaries": true
	}
}
```

Sharecode:
`CDS:EV2:H4sIAAAAAAAA_62WUW_aMBDHv0pk8TZA1bS98JYm2VopEJSkZdVURcY5wGriRLbDhhDffQ7QyIyEhpI3Yv_v5_-dj5O3aLFGo-99JCSnRKKR5AX0UQoSo9EWMZwCGqExJkaK85yypUB9hAu5yrha7_VIGkcxJCCh11M7MQjCaS5pxtT2lMNgXrA4gbgKNxYZVx_EC4ZKvwYuDtozVEIJMFGebuaYrGDwdXhneL5hWYP7l8G34Z3SEA4xlaLUsI1BMqaSmBcy48KQmWGNbeOLYe-R5WE0VkJ1tPopNkJCqgJ_7xdedyopUroWZdYT8zkKnV9hFISmHyrRFr3BRgUXeRlb5MCtLE0xi9_rhRPpHbNe4ESoFbGiC3n82r32UeC4XTHL7RJZ2XQmtgaMsz_sdpu3M3Wb7uPEiVznh554Akp1i8-uoGdG_cefDzqU0-WqA6udYHWzM8-3WxXgiNCgh1PqrHYFPTPaLv2rrXaCfTdrN7TVHJM3ocYQtLyuE9b_Dg9D7kpS3bU0u6pP94TV0lUzqRoVT9PL4-wcUd_SFdD2ZpOPhk9bqPfsR2ULWg-m_8m2bvhfn5A_24UX2GU5OnOtl6MCd2NaR9sNnq_p1AslsZuct27eD-6yk36up3bR1Cdky5u-aEBSO1Aq8ZNerr8XtVMzCB1Nvb6oVt3kWGFkuq4WghtC1DtrkeDl_pWVqccfpzE8Y0aTBE_wmi6xPpsJz4RwKYOALtlYyVNg1QuVKekaArlJYJbx-D5T70zMKYjjUbt_BF9c9NoKAAA:3E04D64F08386F7DE369BDE50FC099C1F1E4DCD5EF3A9EE2B6409036`

## builtin:readline

JSON:

```json
{
	"fv": 5,
	"strict": true,
	"meta": {
		"name": "GNU Readline",
		"author": "$$cmd_delete$$",
		"description": "Pre-bundled GNU Readline-style mappings. Note that these may not perfectly mirror Readline's behavior.",
		"version": "$$cmd_delete$$",
		"license": "Apache-2.0 OR CC-BY-4.0",
		"credits": "The original program(s) and any contributors to CMD + Delete.",
		"id": "readline",
		"systems": [
			"mac",
			"windows",
			"linux"
		]
	},
	"actions": {
		"NAV_LINE_LEFT": [
			{
				"key": "a",
				"control": true,
				"shift": false
			}
		],
		"NAV_LINE_RIGHT": [
			{
				"key": "e",
				"control": true,
				"shift": false
			}
		],
		"SEL_LINE_LEFT": [
			{
				"key": "a",
				"control": true,
				"shift": true
			}
		],
		"SEL_LINE_RIGHT": [
			{
				"key": "e",
				"control": true,
				"shift": true
			}
		],
		"NAV_WORD_LEFT": [
			{
				"key": "b",
				"altOption": true,
				"shift": false
			}
		],
		"NAV_WORD_RIGHT": [
			{
				"key": "f",
				"altOption": true,
				"shift": false
			}
		],
		"SEL_WORD_LEFT": [
			{
				"key": "b",
				"altOption": true,
				"shift": true
			}
		],
		"SEL_WORD_RIGHT": [
			{
				"key": "f",
				"altOption": true,
				"shift": true
			}
		],
		"DEL_LINE_LEFT": [
			{
				"key": "u",
				"control": true
			}
		],
		"DEL_LINE_RIGHT": [
			{
				"key": "k",
				"control": true
			}
		],
		"DEL_WORD_LEFT": [
			{
				"key": "w",
				"control": true
			},
			{
				"key": "backspace",
				"altOption": true
			}
		],
		"DEL_WORD_RIGHT": [
			{
				"key": "d",
				"altOption": true
			}
		],
		"SEL_TEXT_UP": [
			{
				"key": "p",
				"control": true,
				"shift": true
			}
		],
		"SEL_TEXT_DOWN": [
			{
				"key": "n",
				"control": true,
				"shift": true
			}
		],
		"OVR_NAV_CHAR_LEFT": [
			{
				"key": "b",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "left",
				"shift": false
			}
		],
		"OVR_NAV_CHAR_RIGHT": [
			{
				"key": "f",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "right",
				"shift": false
			}
		],
		"OVR_SEL_CHAR_LEFT": [
			{
				"key": "b",
				"control": true,
				"shift": true,
				"altOption": false
			},
			{
				"key": "left",
				"shift": true
			}
		],
		"OVR_SEL_CHAR_RIGHT": [
			{
				"key": "f",
				"control": true,
				"shift": true,
				"altOption": false
			},
			{
				"key": "right",
				"shift": true
			}
		],
		"OVR_DEL_CHAR_LEFT": [
			{
				"key": "h",
				"control": true,
				"altOption": false
			},
			{
				"key": "backspace",
				"altOption": false
			}
		],
		"OVR_DEL_CHAR_RIGHT": [
			{
				"key": "d",
				"control": true,
				"altOption": false
			},
			{
				"key": "delete"
			}
		],
		"OVR_NAV_TEXT_UP": [
			{
				"key": "p",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "up",
				"shift": false
			}
		],
		"OVR_NAV_TEXT_DOWN": [
			{
				"key": "n",
				"control": true,
				"shift": false,
				"altOption": false
			},
			{
				"key": "down",
				"shift": false
			}
		],
		"OVR_PASTE": [
			{
				"key": "y",
				"control": true,
				"altOption": false
			}
		]
	},
	"flags": {
		"overrideVanillaNavigation": true,
		"crossLineSignMovement": true,
		"nativeStyleWordBoundaries": true
	}
}
```

Sharecode:
`CDS:EV2:H4sIAAAAAAAA_51WXW_aMBT9K5bFw6YBQtWmSbxRwtpKFBDQdtNWIRNfiFXHjmwHFiH--66hpeEjhewBpMT33HPP8UmcFZ0taPNblVpnROho05kUqjQGx2hzRRWLgTbpTe-BDIFxKRTQKmWpi7TB-5VKGPMJBwkOKhVc4WBDIxIntMLlgYHaNFVcAif5FjXrMgkkZkki1NzWSU87IC5iDv_A-pWMKO1IAmYGoZMZiYUx2uw6_EkbjavvlkwhYguhTR25F2DslvdoLClCUNYraSUsjKB2VW-Q_pC027XrX7Wv9QbWhAa4cBZrxhEQbcRcKCZJYvTcsPiT_UyY4vjLSKgVmjVNnTaWOE3a9wH5QoINnR9EcGxi3u2ymXUQY-ffNGYh3lgKxfXSbgZT6V_6vEZPQ2-a9ab3Wo-T7l2vM-l2fowRtaIvkGFL5qf03Fq-7ZONxAw3bcakhfVz9R06vLu5zWPhPHbU6Zak9Rd7yMtZ36B-4Kf-MDgknfqYSdd_jVKx2g34kHd2CdpPXZY6r7g08xs4KDA6PXRrr_iQ6aWo-pSm5VFxdSeXhS8Wnwo4nnyv4yE_P13vnRl3fo4nD4NccXJRhja4oP_UyyHVWWT_cTjxSWjftoan9vKD2O8p2AZj54sELDtOzR7bqd3_Tzp830RFfN6bcuq2F5eKyzu547pc2zmyA2l5tqBAWXRMVty_IMF7FgZFsngZpu2RQvM5KJP1syFIkw8SV-7pOMuFJ5AqYBu0RuNOjiW7wCN_hs0km29OMI1nsREcHpkSUrIentFzln8jhkZb28XjcSTm6h7LY1C7JCksXcDIfyM8acOvNX5CMCPAvmZn_Q9Oz7VMtQgAAA:33EA7B5AD8EBCEA8171D1EF94BD971761CCFDC9973688FE84E068906`

## builtin:vanilla

JSON:

```json
{
	"fv": 5,
	"strict": true,
	"meta": {
		"name": "Vanilla mappings",
		"author": "$$cmd_delete$$",
		"description": "Pre-bundled mappings for vanilla behavior.",
		"version": "$$cmd_delete$$",
		"license": "Apache-2.0 OR CC-BY-4.0",
		"credits": "Any contributors to CMD + Delete.",
		"id": "vanilla",
		"systems": [
			"windows",
			"mac",
			"linux"
		]
	},
	"actions": {},
	"flags": {
		"overrideVanillaNavigation": false,
		"crossLineSignMovement": false,
		"nativeStyleWordBoundaries": false
	}
}
```

Sharecode:
`CDS:EV2:H4sIAAAAAAAA_2WQQUsDMRCF_0oY9ma3FNHL3mx7tCoWFBGRNJndDiSTJcluLaX_3Um7ePGW4X1v8t6coB2huZ9BypFMhibHAWfgMWtoTsDaIzTwppmc08rrvifuEsxAD3kfomhVZbz9tugwY1WJYjGZSH2mwCK_RKx3A1uH9s-u2hDVOO3c4V6PFOJcrCPGdLX92-rIIKcS5qHXZo_17Xyhnl_ValUvP-q7-UIYE9FSToXhozKBpdNuyCEmlYNabdbqRq0vK8tnZAWcUsiYjimjF_MnHIhtOJSWXpvL3zz8wNdZWptSS6CTDK3TXXlCkNyRLE5nepI-nb72b7VLWJKFlB6JcUsdb4T3yPlPZYFH3Oajw_cQ7TLIvXQkTBNxPv8CyEHmCacBAAA:D81A45991683DFF840AE167A75982FD034867E970563C0C63AEBF6DF`

## builtin:windows_linux

JSON:

```json
{
	"fv": 5,
	"strict": true,
	"meta": {
		"name": "Windows/Linux mappings",
		"author": "$$cmd_delete$$",
		"description": "Pre-bundled mappings for Windows and Linux.",
		"version": "$$cmd_delete$$",
		"license": "Apache-2.0 OR CC-BY-4.0",
		"credits": "Any contributors to CMD + Delete.",
		"id": "windows_linux",
		"systems": [
			"windows",
			"linux"
		]
	},
	"actions": {
		"NAV_TEXT_START": [
			{
				"key": "home",
				"control": true,
				"shift": false
			}
		],
		"SEL_TEXT_START": [
			{
				"key": "home",
				"control": true,
				"shift": true
			}
		],
		"NAV_TEXT_END": [
			{
				"key": "end",
				"control": true,
				"shift": false
			}
		],
		"SEL_TEXT_END": [
			{
				"key": "end",
				"control": true,
				"shift": true
			}
		],
		"NAV_LINE_LEFT": [
			{
				"key": "home",
				"control": false,
				"shift": false
			}
		],
		"SEL_LINE_LEFT": [
			{
				"key": "home",
				"control": false,
				"shift": true
			}
		],
		"NAV_LINE_RIGHT": [
			{
				"key": "end",
				"control": false,
				"shift": false
			}
		],
		"SEL_LINE_RIGHT": [
			{
				"key": "end",
				"control": false,
				"shift": true
			}
		],
		"NAV_WORD_LEFT": [
			{
				"key": "left",
				"control": true,
				"shift": false
			}
		],
		"SEL_WORD_LEFT": [
			{
				"key": "left",
				"control": true,
				"shift": true
			}
		],
		"NAV_WORD_RIGHT": [
			{
				"key": "right",
				"control": true,
				"shift": false
			}
		],
		"SEL_WORD_RIGHT": [
			{
				"key": "right",
				"control": true,
				"shift": true
			}
		],
		"DEL_WORD_LEFT": [
			{
				"key": "backspace",
				"control": true
			}
		],
		"DEL_WORD_RIGHT": [
			{
				"key": "delete",
				"control": true
			}
		],
		"SEL_TEXT_UP": [
			{
				"key": "up",
				"shift": true
			}
		],
		"SEL_TEXT_DOWN": [
			{
				"key": "down",
				"shift": true
			}
		],
		"OVR_NAV_CHAR_LEFT": [
			{
				"key": "left",
				"control": false,
				"shift": false
			}
		],
		"OVR_NAV_CHAR_RIGHT": [
			{
				"key": "right",
				"control": false,
				"shift": false
			}
		],
		"OVR_SEL_CHAR_LEFT": [
			{
				"key": "left",
				"control": false,
				"shift": true
			}
		],
		"OVR_SEL_CHAR_RIGHT": [
			{
				"key": "right",
				"control": false,
				"shift": true
			}
		],
		"OVR_DEL_CHAR_LEFT": [
			{
				"key": "backspace",
				"control": false,
				"shift": false
			}
		],
		"OVR_DEL_CHAR_RIGHT": [
			{
				"key": "delete",
				"control": false,
				"shift": false
			}
		],
		"OVR_NAV_TEXT_UP": [
			{
				"key": "up",
				"control": false,
				"shift": false
			}
		],
		"OVR_NAV_TEXT_DOWN": [
			{
				"key": "down",
				"control": false,
				"shift": false
			}
		],
		"OVR_COPY": [
			{
				"key": "c",
				"control": true
			}
		],
		"OVR_CUT": [
			{
				"key": "x",
				"control": true
			}
		],
		"OVR_PASTE": [
			{
				"key": "v",
				"control": true
			}
		],
		"OVR_SELECT_ALL": [
			{
				"key": "a",
				"control": true
			}
		]
	},
	"flags": {
		"overrideVanillaNavigation": true,
		"crossLineSignMovement": true,
		"nativeStyleWordBoundaries": true
	}
}
```

Sharecode:
`CDS:EV2:H4sIAAAAAAAA_51VX2_aMBD_KpbF24BV0_bCW5pka6UUUEhh1VRFJjZgNbGR7UAR4rv3DCVKCQGyx8S_f3c-67Z4tsK9X22sjeKJwT2jctbGGTME97ZYkIzhHp5wQeVafw-4yN9RRpZLLuYatzHJzUIqQLRaSUZjylJmWKsFJ5TpRPGl4VLA8VCxzjQXNGW0oKOZVOhTGRFB0V69C9wVU_rAq8imPGFC20zOkiQL1vnRvUODELlu5_6l87N7B5hEMcqNthixQYkUUNo0N1JpZCRynzz0DXl7SWvGKQDXhxhxaiPAT73RhmUg8e94tPe2h687KDuxdWnbob4zjiP_bxSPIieMgLDFb2wDkgsJrYMw1l6mx8bqBZ9Bl2ck1Wz32sYjP_gPuv2w7MLc73slLhO0gfPt3LJt8Nj348D_fSnz3uu8c3N6xTx8_PMQ1Se_Zt6IXjafDELvNHrKAHVTyxuzK9anwRWfL5qYN-Mf7b2a7FOSvGl4ipVh_UI69Ty86HOUYiyfhyV8vsSVRAXSG0z6ZW25FlX0YBzGtoXugxNe63_N6HyRuNrFCyI2efMc5UoKhYYxyhpeTYqzN3qhGq8uS_WSrzS25t4b0c8Pwy0S7mD4UmIm56Zzj3suF_leBxs6o8gvAVd1QLhL341iJwhKaFJFw96ZpWS-3zoSVqTilI2J4GlK-mTF5-Swaw-vN1FSa1iobMTn4gngGRPFdhcAXbGR2aRsIhW9l7CZieJMf1rtPgDgHxq3FggAAA:29424CC71663B3F62074C90BF358838B949921760136D7001347C52F`
