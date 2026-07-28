
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomQualityInspectionFormId",
    nodeCode: "momQualityInspectionFormId"
})
export class Modalcontainer4046zzpconfigcardQcFormTemplate7277Entity extends Entity {

    @NgField({
        originalDataField: 'MomQualityInspectionFormId',
        dataField: 'momQualityInspectionFormId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQualityInspectionFormId.MomQualityInspectionFormId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momQualityInspectionFormId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momQualityInspectionForm_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQualityInspectionFormId.MomQualityInspectionForm_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momQualityInspectionForm_ID: string;

    @NgField({
        originalDataField: 'name',
        dataField: 'momQualityInspectionForm_name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQualityInspectionFormId.MomQualityInspectionForm_name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momQualityInspectionForm_name: string;

}