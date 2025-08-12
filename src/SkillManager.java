import java.util.HashMap;

public class SkillManager {
	static HashMap<Skill.ID, Skill> skills = new HashMap<>();

	static{
		skills.put(Skill.ID.BASE_SKILL, 
				new Skill(Skill.ID.BASE_SKILL, 
						"Base Skills", 
						"", 
						1, 
						new Skill.BuffType[]{Skill.BuffType.NONE}, 
						new int[]{0},
						""
						)
				);

		skills.put(Skill.ID.SHARPNESS, 
				new Skill(Skill.ID.SHARPNESS, 
						"Sharpness",
						"+5 Attack", 
						5, 
						new Skill.BuffType[]{Skill.BuffType.ATTACK}, 
						new int[]{5}, 
						"",
						new Skill[]{skills.get(Skill.ID.BASE_SKILL)}
						)
				);

		skills.put(Skill.ID.POWER_LIMBS, 
				new Skill(Skill.ID.POWER_LIMBS, 
						"Powerful Limbs", 
						"+5 Attack", 
						10, 
						new 
						Skill.BuffType[]{Skill.BuffType.ATTACK}, 
						new int[]{5}, 
						"",
						new Skill[]{skills.get(Skill.ID.BASE_SKILL), skills.get(Skill.ID.SHARPNESS)}
						)
				);

		skills.put(Skill.ID.EXTRA_SHARP, 
				new Skill(Skill.ID.EXTRA_SHARP, 
						"Extra Sharp", 
						"+10 Attack", 
						15, 
						new Skill.BuffType[]{Skill.BuffType.ATTACK}, 
						new int[]{10}, 
						"",
						new Skill[]{skills.get(Skill.ID.BASE_SKILL), skills.get(Skill.ID.SHARPNESS), skills.get(Skill.ID.POWER_LIMBS)}
						)
				);

		skills.put(Skill.ID.FWB, 
				new Skill(Skill.ID.FWB, 
						"Fallen Warrior's Blessing", 
						"+20 Attack +20 Defense",
						20,
						new Skill.BuffType[]{Skill.BuffType.ATTACK, Skill.BuffType.DEFENSE}, 
						new int[]{20, 20}, 
						"",
						new Skill[]{skills.get(Skill.ID.BASE_SKILL), skills.get(Skill.ID.SHARPNESS), skills.get(Skill.ID.POWER_LIMBS), skills.get(Skill.ID.EXTRA_SHARP)}));

	}
}