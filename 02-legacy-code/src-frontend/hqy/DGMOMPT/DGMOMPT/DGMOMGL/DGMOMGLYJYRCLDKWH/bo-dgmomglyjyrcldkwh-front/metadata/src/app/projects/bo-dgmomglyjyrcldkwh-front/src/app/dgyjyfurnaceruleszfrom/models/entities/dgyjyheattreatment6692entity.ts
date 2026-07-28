
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomHeatNumbePage",
    nodeCode: "momHeatNumbePage"
})
export class DgYjyheatTreatment6692Entity extends Entity {

    @NgField({
        originalDataField: 'MomHeatNumbePage',
        dataField: 'momHeatNumbePage',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHeatNumbePage.MomHeatNumbePage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momHeatNumbePage: string;

    @NgField({
        originalDataField: 'MomNumberPage',
        dataField: 'momHeatNumbePage_MomNumberPage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHeatNumbePage.MomHeatNumbePage_MomNumberPage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momHeatNumbePage_MomNumberPage: string;

}