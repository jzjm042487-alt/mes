
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHA0f4Entity } from './dgmomglljjckgljcsjwha0f4entity';

@NgEntity({
    originalCode: "DGMOMGLHCDYMX",
    nodeCode: "dgmomglhcdymxs",
    allowEmpty: true
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYMXEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgField({
        originalDataField: 'MomTime',
        dataField: 'momTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomTime',
        enableTimeZone: true,
    })
    momTime: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momSubstituteMateriallD',
        originalDataField: 'MomSubstituteMateriallD',
        type: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHA0f4Entity
    })
    momSubstituteMateriallD: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHA0f4Entity;
}