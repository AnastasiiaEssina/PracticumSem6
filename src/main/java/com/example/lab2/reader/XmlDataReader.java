package com.example.lab2.reader;

import com.example.lab2.util.PathParser;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class XmlDataReader implements DataReader {

    @Override
    public String getValue(String filePath, String fieldPath) {
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File(filePath));
            doc.getDocumentElement().normalize();

            Node current = doc.getDocumentElement();

            List<String> path = PathParser.parse(fieldPath);

            for (int i = 0; i < path.size(); i++) {
                String part = path.get(i);
                int index = PathParser.getIndex(part);

                if (index == -1) {
                    // обычный тег
                    List<Node> children = getChildrenByTag(current, part);
                    if (children.isEmpty()) return null;

                    // если следующий элемент — индекс, не выбираем сразу
                    if (i + 1 < path.size() && PathParser.getIndex(path.get(i + 1)) != -1) {
                        current = children.get(0); // временно
                    } else {
                        current = children.get(0);
                    }

                } else {
                    // индекс
                    List<Node> siblings = getSameLevelNodes(current);
                    if (index >= siblings.size()) return null;

                    current = siblings.get(index);
                }
            }

            return current.getTextContent();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Получить ТОЛЬКО прямых детей с нужным тегом
    private List<Node> getChildrenByTag(Node node, String tag) {
        List<Node> result = new ArrayList<>();

        NodeList children = node.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);

            if (child.getNodeType() == Node.ELEMENT_NODE &&
                    child.getNodeName().equals(tag)) {
                result.add(child);
            }
        }
        return result;
    }

    // Получить соседние узлы одного уровня (для индекса)
    private List<Node> getSameLevelNodes(Node node) {
        List<Node> result = new ArrayList<>();

        Node parent = node.getParentNode();
        NodeList siblings = parent.getChildNodes();

        for (int i = 0; i < siblings.getLength(); i++) {
            Node s = siblings.item(i);

            if (s.getNodeType() == Node.ELEMENT_NODE &&
                    s.getNodeName().equals(node.getNodeName())) {
                result.add(s);
            }
        }
        return result;
    }
}